package com.example.sse_sensores.controller;

import com.example.sse_sensores.service.EventoService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class SensorController {

    private final EventoService eventoService;

    public SensorController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping(path = "/sensores/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter stream() {
        return eventoService.addEmitter();
    }
}
