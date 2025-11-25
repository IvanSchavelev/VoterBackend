package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable
import java.time.LocalDateTime

class QuestDto : Serializable {

    @JsonProperty("id")
    var id: Long? = null

    @JsonProperty("text")
    var text: String? = null

    @JsonProperty("limit")
    var limit: Int = 1

    @JsonProperty("start")
    var start: LocalDateTime? = null

    @JsonProperty("end")
    var end: LocalDateTime? = null
}