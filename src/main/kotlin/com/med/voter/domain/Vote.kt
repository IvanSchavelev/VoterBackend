package com.med.voter.domain

import com.fasterxml.jackson.annotation.JsonFormat
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "vote")
class Vote(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="vote_id")
    var id: Long? = null,
    @Column(name="vote_usr_id")
    var userId: Long,
    @Column(name="vote_quest_id")
    var questId: Long,
    @Column(name="vote_time")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "Europe/Moscow")
    var time: LocalDateTime,
    @OneToMany(fetch = FetchType.EAGER, targetEntity = Ans::class, mappedBy = "voteId", cascade = arrayOf(CascadeType.ALL), orphanRemoval = true)
    var ansList: MutableList<Ans> = MutableList(0, {Ans(0, 0, 0)})) {

    override fun hashCode() = 34

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id)"
    }
}