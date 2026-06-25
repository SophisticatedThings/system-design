package artem.streltsov.cache.config

import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.time.LocalDateTime
import java.util.concurrent.ConcurrentHashMap

@Component
class MultiThreadCache<K, V>(
    private val config: CacheConfig
) {
    private data class ValueWrapper<V> (
        val value: V,
        val createdAt: LocalDateTime = LocalDateTime.now()
    )

private val entries = ConcurrentHashMap<K, ValueWrapper<V>>(config.size ?: 1000)

fun put(key: K, elem: V) =
        entries.compute(key) { k, _ ->
            ValueWrapper(elem)
        }.let { it?.value }

fun get(key: K) =
        entries.get(key)?.value

     @Scheduled(cron = "#{cacheConfig.evictionFrequencyCron}")
fun evict() {
        val ttl = (config.evictStrategy as CacheConfig.TTLEvictionStrategy).ttl ?: return
        entries.entries.removeIf {
            it.value.createdAt.plusNanos(ttl * 1_000_000).isAfter(LocalDateTime.now())
        }
    }

}