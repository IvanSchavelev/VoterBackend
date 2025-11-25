package com.med.voter.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType

@Entity
@Table(name = "article")
class Article (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="art_id")
    override var id: Long?,
    @Column(name="art_date")
    var date: String,
    @Column(name="art_header")
    var header: String,
    @Column(name="art_text")
    var text: String) : SimpleEntity<Long>() {
}
