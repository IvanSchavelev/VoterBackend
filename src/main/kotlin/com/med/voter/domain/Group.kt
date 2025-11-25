package com.med.voter.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType

@Entity
@Table(name = "grp")
class Group (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="grp_id")
    /*override*/ var id: Long?,

    @Column(name="grp_name")
    val name: String

) /*: SimpleEntity<Long>()*/ {
    override fun hashCode() = 22

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id)"
    }
}
