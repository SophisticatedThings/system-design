package artem.streltsov.cache.config

import artem.streltsov.systemdesign.util.Constants.CACHE_PATH
import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = CACHE_PATH)
data class CacheConfig (
    val size: Int? = 1000,
    val evictionFrequencyCron: String? = "0 0 * * * ?",
    val evictStrategy: EvictionStrategy? = TTLEvictionStrategy()
) {

    abstract class EvictionStrategy

    data class TTLEvictionStrategy(
        val ttl: Long? = 10_000_000
    ) : EvictionStrategy()
}