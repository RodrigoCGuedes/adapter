package com.example.adapter.domain;

import com.example.adapter.pattern.MedidorCelsius;

public class EstacaoMeteorologica {
    private final MedidorCelsius medidor;

    public EstacaoMeteorologica(MedidorCelsius medidor) {
        this.medidor = medidor;
    }

    public void registrarTemperatura(double celsius) {
        this.medidor.setTemperaturaCelsius(celsius);
    }

    public double lerTemperatura() {
        return this.medidor.getTemperaturaCelsius();
    }
}