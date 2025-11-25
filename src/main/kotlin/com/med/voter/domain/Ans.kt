package com.med.voter.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "ans")
class Ans(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ans_id")
    var id: Long?,

    @Column(name="ans_vote_id")
    var voteId: Long?,

    @Column(name="ans_opt_id")
    val optId: Long) {

    override fun hashCode() = 35

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id)"

    }
}