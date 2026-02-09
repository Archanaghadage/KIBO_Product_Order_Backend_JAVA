package com.jsp.rest.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EventModel {

    private String eventId;
    private String topic;      // product.created, product.updated
    private String entityId;   // productCode
    private String timestamp;

    
}
