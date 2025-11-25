package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable
import java.time.LocalDateTime

class VoteDto : Serializable {

    @JsonProperty("questId")
    var questId: Long = 0

    /*@JsonProperty("time")
    var time: LocalDateTime? = null*/

    @JsonProperty("optIds")
    var optIds: MutableList<Long> = MutableList(0, {0})
}