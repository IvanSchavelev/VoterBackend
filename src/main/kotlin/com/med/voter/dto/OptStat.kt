package com.med.voter.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.io.Serializable

class OptStat(
    @JsonProperty("id")
    var id: Long = 0,

    @JsonProperty("text")
    var text: String? = null,

    @JsonProperty("cnt")
    var cnt: Long = 0

) : Serializable {}