package com.med.voter.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType

@Entity
@Table(name = "opt")
class Opt (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="opt_id")
    var id: Long?,

    @Column(name="opt_quest_id")
    var questId: Long?,

    @Column(name="opt_text")
    val text: String) {

    override fun hashCode() = 33

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id)"
    }
}
