package com.jsp.rest.WebHook;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.model.EventModel;

@RestController
@RequestMapping("/kibo/webhook")
public class KiboWebhookController {

    @PostMapping("/product")
    public ResponseEntity<String> receive(@RequestBody EventModel event) {
    	
        System.out.println("Event received");
        System.out.println("Topic: " + event.getTopic());
        System.out.println("Product Code: " + event.getEntityId());

        return ResponseEntity.ok("OK");
    }
}
