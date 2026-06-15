package com.example.sse_sensores.service;

import com.example.sse_sensores.model.LeituraTemperatura;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class EventoService {

    private static final Logger logger = Logger.getLogger(EventoService.class.getName());

    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SseEmitter addEmitter() {
        SseEmitter emitter = new SseEmitter(0L); // sem timeout

        emitters.add(emitter);

        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitter.onError((e) -> emitters.remove(emitter));

        return emitter;
    }

    @Async("taskExecutor")
    public void publicar(LeituraTemperatura leitura) {
        List<SseEmitter> emittersMortos = new CopyOnWriteArrayList<>();

        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event()
                        .id(String.valueOf(leitura.getTimestamp()))
                        .name("leitura-temperatura")
                        .data(leitura));
            } catch (IOException e) {
                logger.log(Level.WARNING, "Erro ao enviar evento para emitter, removendo.", e);
                emittersMortos.add(emitter);
            }
        }

        emitters.removeAll(emittersMortos);
    }
}
