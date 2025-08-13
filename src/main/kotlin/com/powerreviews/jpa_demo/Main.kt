package com.powerreviews.jpa_demo

import com.powerreviews.jpa_demo.entity.Customer
import com.powerreviews.jpa_demo.repository.CustomerRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Bean
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

@SpringBootApplication
class Main {
    @Bean
    fun demo(repository: CustomerRepository): CommandLineRunner {
        return CommandLineRunner { _: Array<String?>? ->
            // save a few customers
            repository.save<Customer?>(Customer("Jack", "Bauer"))
            repository.save<Customer?>(Customer("Chloe", "O'Brian"))
            repository.save<Customer?>(Customer("Kim", "Bauer"))
            repository.save<Customer?>(Customer("David", "Palmer"))
            repository.save<Customer?>(Customer("Michelle", "Kessler"))

            // fetch all customers
            log.info("Customers found with findAll():")
            log.info("-------------------------------")
            repository.findAll().forEach(Consumer { customer: Customer? ->
                log.info(customer.toString())
            })
            log.info("")

            // fetch an individual customer by ID
            val customer: Customer? = repository.findById(1L).getOrNull()
            log.info("Customer found with findById(1L):")
            log.info("--------------------------------")
            log.info(customer.toString())
            log.info("")

            // fetch customers by last name
            log.info("Customer found with findByLastName('Bauer'):")
            log.info("--------------------------------------------")
            repository.findByLastName("Bauer").forEach(Consumer { bauer: Customer? ->
                log.info(bauer.toString())
            })
            log.info("")
        }
    }

    companion object {
        private val log: Logger = LoggerFactory.getLogger(Main::class.java)

        @JvmStatic
        fun main(args: Array<String>) {
            SpringApplication.run(Main::class.java)
        }
    }
}