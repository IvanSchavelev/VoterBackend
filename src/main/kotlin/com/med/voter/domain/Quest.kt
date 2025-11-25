package com.med.voter.domain

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.OneToMany
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.format.annotation.DateTimeFormat.ISO
import java.time.LocalDateTime

@Entity
@Table(name = "quest")
class Quest(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="quest_id")
    var id: Long? = 0,
    @Column(name="quest_usr_id")
    var userId: Long,
    @Column(name="quest_text")
    var text: String? = null,
    @Column(name="quest_limit")
    var limit: Int = 1,
    @Column(name="quest_start")
    //@JsonProperty("start")
    //@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "Europe/Moscow")
    var start: LocalDateTime?,
    @Column(name="quest_end")
    //@JsonProperty("end")
    //@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "Europe/Moscow")
    var end: LocalDateTime?,
    @OneToMany(fetch = FetchType.EAGER, targetEntity = Opt::class, mappedBy = "questId")
    /*@JoinTable(
        name = "opt",
        joinColumns = [JoinColumn(name = "opt_quest_id", referencedColumnName = "quest_id")]
    )*/
    //var groups: Set<Group> = HashSet()
    var optList: MutableList<Opt> = MutableList(0, {Opt(0, 0, "")})
)/*: SimpleEntity<Long>()*/ {
    override fun hashCode() = 32

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id)"
    }
}