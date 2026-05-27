package com.example.adapter.pattern;

public class AdaptadorTemperatura implements MedidorCelsius {
    private final TermometroFahrenheit termometroFahrenheit;

    public AdaptadorTemperatura(TermometroFahrenheit termometroFahrenheit) {
        this.termometroFahrenheit = termometroFahrenheit;
    }

    @Override
    public double getTemperaturaCelsius() {
        return (this.termometroFahrenheit.getTemperaturaFahrenheit() - 32) * 5 / 9;
    }

    @Override
    public void setTemperaturaCelsius(double temperaturaCelsius) {
        this.termometroFahrenheit.setTemperaturaFahrenheit((temperaturaCelsius * 9 / 5) + 32);
    }
}