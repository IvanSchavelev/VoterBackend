package com.med.voter.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany

@Entity
@Table(name = "usr")
class User (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="usr_id")
    /*override*/ var id: Long? = 0,
    @Column(name="usr_login")
    var username: String?=null,
    @Column(name="usr_name")
    var fullname: String?=null,
    @Column(name="usr_pwd")
    var password: String?=null,
    @Column(name="usr_active")
    var active: Boolean = true,
    @ManyToMany(fetch = FetchType.EAGER, targetEntity = Group::class)
    @JoinTable(
        name = "usrgrp",
        joinColumns = [JoinColumn(name = "usrgrp_usr_id", referencedColumnName = "usr_id")],
        inverseJoinColumns = [JoinColumn(name = "usrgrp_grp_id", referencedColumnName = "grp_id")]
    )
    //var groups: Set<Group> = HashSet()
    var groups: MutableList<Group> = MutableList(0, {Group(0, "")})
)/*: SimpleEntity<Long>()*/ {
    override fun hashCode() = 21

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id)"
    }
}