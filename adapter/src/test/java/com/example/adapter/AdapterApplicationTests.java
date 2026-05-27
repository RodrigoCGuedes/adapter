package com.example.adapter;

import com.example.adapter.domain.EstacaoMeteorologica;
import com.example.adapter.pattern.AdaptadorTemperatura;
import com.example.adapter.pattern.TermometroFahrenheit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdapterApplicationTests {

	@Test
	void deveRegistrarEmCelsiusESalvarEmFahrenheit() {
		TermometroFahrenheit termometroFahrenheit = new TermometroFahrenheit();
		AdaptadorTemperatura adapter = new AdaptadorTemperatura(termometroFahrenheit);
		EstacaoMeteorologica estacao = new EstacaoMeteorologica(adapter);

		estacao.registrarTemperatura(25.0);

		assertEquals(25.0, estacao.lerTemperatura(), 0.01);
		assertEquals(77.0, termometroFahrenheit.getTemperaturaFahrenheit(), 0.01);
	}

	@Test
	void deveAlterarEmFahrenheitERefletirEmCelsius() {
		TermometroFahrenheit termometroFahrenheit = new TermometroFahrenheit();
		AdaptadorTemperatura adapter = new AdaptadorTemperatura(termometroFahrenheit);
		EstacaoMeteorologica estacao = new EstacaoMeteorologica(adapter);

		termometroFahrenheit.setTemperaturaFahrenheit(104.0);

		assertEquals(40.0, estacao.lerTemperatura(), 0.01);
	}
}