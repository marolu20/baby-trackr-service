package com.babytrackr.service.controller.model.request

import jakarta.validation.constraints.NotEmpty
import java.time.Instant

data class UpdateEventRequestDto(
    @field:NotEmpty(message = "payload required")
    val payload: Map<String, Any>,
    val eventTime: Instant? = null,
)
