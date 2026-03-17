package ar.com.jconte.repartija.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import ar.com.jconte.repartija.utils.Messages;

@RestController
@RequestMapping("/api")
public class PingController {

    @Operation(summary = Messages.PING_SUMMARY, description = Messages.PING_DESCRIPTION)
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}
