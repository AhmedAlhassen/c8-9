package com.example.demo;

import io.camunda.client.CamundaClient;
import io.camunda.client.spring.event.CamundaPostDeploymentSpringEvent;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "camunda.client.enabled", havingValue = "true", matchIfMissing = true)
public class DemoProcessStarter {

	private static final Logger LOG = LoggerFactory.getLogger(DemoProcessStarter.class);

	private final CamundaClient camundaClient;

	public DemoProcessStarter(final CamundaClient camundaClient) {
		this.camundaClient = camundaClient;
	}

	@EventListener
	public void startDemoProcess(final CamundaPostDeploymentSpringEvent event) {
		LOG.info("Camunda deployment completed with {} deployment result(s)", event.getDeployments().size());

		final var processInstance = camundaClient
				.newCreateInstanceCommand()
				.bpmnProcessId("demo-process")
				.latestVersion()
				.variables(Map.of("message", "Hello from the Camunda 8.9 Spring Boot POC"))
				.send()
				.join();

		LOG.info(
				"Started demo process instance key={} definitionKey={}",
				processInstance.getProcessInstanceKey(),
				processInstance.getProcessDefinitionKey());
	}
}
