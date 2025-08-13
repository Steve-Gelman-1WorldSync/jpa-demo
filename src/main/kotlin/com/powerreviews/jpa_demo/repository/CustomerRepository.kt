package com.powerreviews.jpa_demo.repository

import com.powerreviews.jpa_demo.entity.Customer
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface CustomerRepository: CrudRepository<Customer, Long> {
    fun findByLastName(lastName: String): List<Customer>
    // Already defined: fun findById(id: Long): Customer?
}
