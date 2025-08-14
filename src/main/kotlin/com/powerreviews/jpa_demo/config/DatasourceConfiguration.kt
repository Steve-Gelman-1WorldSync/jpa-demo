package com.powerreviews.jpa_demo.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.jdbc.DataSourceBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import javax.sql.DataSource

@Configuration
class DatasourceConfiguration {

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.jpa-demo")
    fun getDataSource(): DataSource {
        val dataSourceBuilder = DataSourceBuilder.create()
        return dataSourceBuilder.build()
    }
}