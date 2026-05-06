package com.medidores.medidores.WsWasion;

import java.util.Collections;
import java.util.Date;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.medidores.medidores.inputJson.InputLoginWasion;
import com.medidores.medidores.inputJson.OnDemand.InputOnDemandWasion;
import com.medidores.medidores.inputJson.OnDemand.OutputOnDemandWasion;
import com.medidores.medidores.outputJson.OutputLoginWasion;

public class WsWasionMedidores {
	public WsWasionMedidores() {
		// TODO Auto-generated constructor stub
	}

	private static final String BASE_URL = "http://172.17.46.188:9076/third";
	private static final String URL_AUTHORIZATION = BASE_URL + "/authorization_service";
	private static final String URL_ON_DEMAND_PARAM_READ = BASE_URL + "/ondemand_param_read";

	public OutputLoginWasion obtenerToken(InputLoginWasion inputLoginWasion) {

		RestTemplate restTemplate = new RestTemplate();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<InputLoginWasion> entity = new HttpEntity<>(inputLoginWasion, headers);

		OutputLoginWasion response = restTemplate.postForObject(URL_AUTHORIZATION, entity, OutputLoginWasion.class);

		return response;
	}

	public OutputOnDemandWasion leerParametroMedidor(String token, InputOnDemandWasion inputOnDemandWasion)
			throws Exception {

		OutputOnDemandWasion salida = new OutputOnDemandWasion();
		try {
			RestTemplate restTemplate = new RestTemplate();

			InputOnDemandWasion request = inputOnDemandWasion;

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
			headers.set("token", token);

			HttpEntity<InputOnDemandWasion> entity = new HttpEntity<>(request, headers);

			OutputOnDemandWasion response = restTemplate.postForObject(URL_ON_DEMAND_PARAM_READ, entity,
					OutputOnDemandWasion.class);

			if (response != null) {
				System.out.println(new Date() + "----" + response);
				return response;
			}
			return salida;
		} catch (RestClientException e) {
			throw new Exception("Error: " + e.getMessage());
		}
	}

}
