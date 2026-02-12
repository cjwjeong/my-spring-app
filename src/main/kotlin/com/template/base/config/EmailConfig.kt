package com.template.base.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "email")
class EmailConfig {
    var fromEmail: String = "noreply@example.com"
    var fromName: String = "My Service"
    var serviceDomain: String = "http://localhost:8080"
}
