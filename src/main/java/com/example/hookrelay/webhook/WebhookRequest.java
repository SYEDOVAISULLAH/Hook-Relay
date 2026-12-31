package com.example.hookrelay.webhook;

import com.fasterxml.jackson.databind.JsonNodde;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record WebhookRequest(

    @NotBlank(message = "Event type must not be blank")
    String eventType,

    @NotBlank(message = "DestinationURL must not be blank")
    @URL(message = "DestinationURL must be a valid URL")
    String destinationUrl,

    @NotNull(message = "Payload must not be null")
    JsonNode payload,

    @Size(max = 225, message = "idempotencyKey must not exceed 225 characters")
    String idempotencyKey
){

}