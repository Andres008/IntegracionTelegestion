package com.medidores.medidores.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medidores.medidores.WsWasion.WsWasionMedidores;
import com.medidores.medidores.inputJson.InputLoginSodig;
import com.medidores.medidores.inputJson.InputLoginWasion;
import com.medidores.medidores.outputJson.OutputLoginSodig;
import com.medidores.medidores.outputJson.OutputLoginWasion;
import com.medidores.medidores.outputJson.OutputParamLogin;

@RestController
@RequestMapping("/login")
public class WsMedidoresService {

	public WsMedidoresService() {
		super();
	}

	/*
	 * Servicio Web para login
	 */
	@PostMapping(produces = "application/json")
	public OutputLoginSodig login(@RequestBody InputLoginSodig inputLoginSodig) {
		WsWasionMedidores wsWasionMedidores = new WsWasionMedidores();
		InputLoginWasion inputLoginWasion = new InputLoginWasion(inputLoginSodig.getUserName(),
				inputLoginSodig.getPassword());
		OutputLoginWasion outputLoginWasion = wsWasionMedidores.obtenerToken(inputLoginWasion);
		return new OutputLoginSodig("Authorization", "xx",
				new OutputParamLogin(outputLoginWasion.getTime(), outputLoginWasion.getData().getToken()));
	}

	@GetMapping(produces = "application/json")
	public OutputLoginSodig getInformation() {
		return new OutputLoginSodig("Ejemplo", "Ejemplo", new OutputParamLogin("Ejemplo", "Ejemplo"));
	}
}
