package com.template.base.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "cors")
data class CorsProperties(
    val allowedOrigins: String = "",
) {
    fun getAllowedOriginsList(): List<String> = allowedOrigins.split(",").map { it.trim() }.filter { it.isNotEmpty() }
}
