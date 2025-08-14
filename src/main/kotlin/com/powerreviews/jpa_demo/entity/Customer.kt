package com.powerreviews.jpa_demo.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(schema = "jpa_demo", name = "customer")
data class Customer(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    val id: Long? = null,
    @Column(name="first_name", nullable = false)
    val firstName: String,
    @Column(name="last_name", nullable = false)
    val lastName: String,
)
{
    constructor(firstName: String, lastName: String) : this(null, firstName, lastName)
    
    override fun toString(): String {
        return "Customer(id=$id, firstName='$firstName', lastName='$lastName')"
    }
}