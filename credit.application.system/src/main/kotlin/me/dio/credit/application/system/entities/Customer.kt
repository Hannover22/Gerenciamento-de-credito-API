package me.dio.credit.application.system.entities
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.OneToMany
import org.flywaydb.core.internal.proprietaryStubs.GenerateCommandExtensionStub

@Entity
@Table(name = "Cliente")

class Customer {
    @Column(nullable = false) var firstName: String = ""
    @Column(nullable = false)var lastName: String = ""
    @Column(nullable = false, unique = true)var cpf: String = ""
    @Column(nullable = false, unique = true)var email: String = ""
    @Column(nullable = false)var password: String = ""
    @Column(nullable = false) @Embedded var address: Address = Address()
    @Column(nullable = false) @OneToMany(
        fetch = FetchType.LAZY, cascade = [CascadeType.REMOVE, CascadeType.PERSIST],
        mappedBy = "customer"
    )var credits: MutableList<Credit> = mutableListOf()
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) val id: Long = 0
}