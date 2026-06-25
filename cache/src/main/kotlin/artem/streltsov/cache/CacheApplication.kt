package artem.streltsov.cache

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication
@ConfigurationPropertiesScan
class CacheApplication

fun main(args: Array<String>) {
	runApplication<CacheApplication>(*args)
}
