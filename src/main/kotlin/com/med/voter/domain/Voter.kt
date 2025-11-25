package com.med.voter.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import java.time.LocalDate

@Entity
@Table(name = "voter")
class Voter(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="voter_id")
    var id: Long?,
    @Column(name="voter_usr_id")
    var userId: Long?,
    @Column(name="voter_sex")
    var sex: String?,
    @Column(name="voter_birthdate")
    var birthdate: LocalDate?
) {
        override fun hashCode() = 31

        override fun toString(): String {
            return "${this.javaClass.simpleName}(id=$id)"
        }
}