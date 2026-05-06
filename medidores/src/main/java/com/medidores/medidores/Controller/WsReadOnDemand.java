package com.medidores.medidores.Controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medidores.medidores.WsWasion.WsWasionMedidores;
import com.medidores.medidores.inputJson.OnDemand.InputDevicesSodig;
import com.medidores.medidores.inputJson.OnDemand.InputItemsSodig;
import com.medidores.medidores.inputJson.OnDemand.InputOnDemandWasion;
import com.medidores.medidores.inputJson.OnDemand.InputOndemandSodig;
import com.medidores.medidores.inputJson.OnDemand.OutputOnDemandItemSodig;
import com.medidores.medidores.inputJson.OnDemand.OutputOnDemandWasion;
import com.medidores.medidores.inputJson.OnDemand.OutputOndemanDeviceSodig;
import com.medidores.medidores.inputJson.OnDemand.OutputOndemanSodig;

@RestController
@RequestMapping("/onDemand")
public class WsReadOnDemand {

	private static final int MAX_PETICIONES_SIMULTANEAS = 100;
	private static final int TIEMPO_ESPERA_ENTRE_LOTES_SEGUNDOS = 30;
	private static final int TIMEOUT_LOTE_MINUTOS = 3;

	private final ExecutorService executorService = Executors.newFixedThreadPool(MAX_PETICIONES_SIMULTANEAS);

	public WsReadOnDemand() {
		super();
	}

	@PostMapping(produces = "application/json")
	public OutputOndemanSodig readOnDemand(@RequestHeader(value = "token", required = false) String token,
			@RequestBody InputOndemandSodig inputOndemandSodig) {
		System.out.println("Empieza: " + new Date() + " numero de medidores:" + inputOndemandSodig.getList().size());
		OutputOndemanSodig respuesta = new OutputOndemanSodig();
		respuesta.setInterfaceCode("ReadRealtimeData");
		respuesta.setMessageID(String.valueOf(System.currentTimeMillis()));
		respuesta.setList(new ArrayList<>());

		if (token == null || token.trim().isEmpty()) {
			return respuesta;
		}

		if (inputOndemandSodig == null || inputOndemandSodig.getList() == null
				|| inputOndemandSodig.getList().isEmpty()) {

			return respuesta;
		}

		WsWasionMedidores wasionMedidores = new WsWasionMedidores();

		List<Callable<Void>> tareas = new ArrayList<>();

		for (InputDevicesSodig deviceSodig : inputOndemandSodig.getList()) {

			if (deviceSodig == null) {
				continue;
			}

			OutputOndemanDeviceSodig deviceResponse = new OutputOndemanDeviceSodig();
			deviceResponse.setDeviceId(deviceSodig.getDeviceId());
			deviceResponse.setDeviceType("Meter");
			deviceResponse.setData(new ArrayList<>());

			respuesta.getList().add(deviceResponse);

			if (deviceSodig.getData() == null || deviceSodig.getData().isEmpty()) {
				continue;
			}

			for (InputItemsSodig itemSodig : deviceSodig.getData()) {

				if (itemSodig == null) {
					continue;
				}

				Callable<Void> tarea = () -> {

					OutputOnDemandItemSodig itemResponse = new OutputOnDemandItemSodig();
					itemResponse.setDataType(itemSodig.getDataType());

					try {
						InputOnDemandWasion inputDemandWasion = new InputOnDemandWasion(deviceSodig.getDeviceId(),
								itemSodig.getDataType());

						OutputOnDemandWasion demandWasion = wasionMedidores.leerParametroMedidor(token,
								inputDemandWasion);

						if (demandWasion != null && demandWasion.getData() != null
								&& demandWasion.getData().getResult() != null) {

							itemResponse.setValue(demandWasion.getData().getResult());

						} else {
							itemResponse.setValue(null);
						}

					} catch (Exception e) {
						itemResponse.setValue(null);
					}

					synchronized (deviceResponse.getData()) {
						deviceResponse.getData().add(itemResponse);
					}

					return null;
				};

				tareas.add(tarea);
			}
		}

		ejecutarTareasPorLotes(tareas);
		System.out.println("Finaliza: " + new Date());
		return respuesta;
	}

	private void ejecutarTareasPorLotes(List<Callable<Void>> tareas) {

		if (tareas == null || tareas.isEmpty()) {
			return;
		}

		int totalTareas = tareas.size();
		int inicio = 0;
		int numeroLote = 1;

		while (inicio < totalTareas) {

			int fin = Math.min(inicio + MAX_PETICIONES_SIMULTANEAS, totalTareas);
			List<Callable<Void>> lote = tareas.subList(inicio, fin);

			try {
				List<Future<Void>> resultados = executorService.invokeAll(lote, TIMEOUT_LOTE_MINUTOS, TimeUnit.MINUTES);

				for (Future<Void> future : resultados) {
					if (future.isCancelled()) {
					}
				}

			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}

			inicio = fin;
			numeroLote++;

			if (inicio < totalTareas) {
				try {

					Thread.sleep(TIEMPO_ESPERA_ENTRE_LOTES_SEGUNDOS * 1000L);

				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}
			}
		}
	}
}