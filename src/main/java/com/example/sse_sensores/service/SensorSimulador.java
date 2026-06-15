package com.example.sse_sensores.service;

import com.example.sse_sensores.model.LeituraTemperatura;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class SensorSimulador {

    private static final String[] SENSORES = {"sala", "server", "externo"};

    @Autowired  
    private EventoService eventoService;
    

    @Scheduled(fixedRate = 2000)
    public void gerarLeituras() {
        for (String sensor : SENSORES) {
            double valor = gerarTemperatura(sensor);
            long timestamp = System.currentTimeMillis();

            LeituraTemperatura leitura = new LeituraTemperatura(sensor, valor, timestamp);
            eventoService.publicar(leitura);
        }
    }

    private double gerarTemperatura(String sensor) {
        double min;
        double max;

        switch (sensor) {
            case "sala":
                min = 20.0;
                max = 28.0;
                break;
            case "server":
                min = 16.0;
                max = 24.0;
                break;
            case "externo":
                min = 10.0;
                max = 35.0;
                break;
            default:
                min = 15.0;
                max = 30.0;
        }

        double valor = ThreadLocalRandom.current().nextDouble(min, max);
        return Math.round(valor * 10.0) / 10.0;
    }
}
