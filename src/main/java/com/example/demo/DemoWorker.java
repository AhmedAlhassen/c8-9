package com.example.demo;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;
import java.time.Instant;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DemoWorker {

	private static final Logger LOG = LoggerFactory.getLogger(DemoWorker.class);

	@JobWorker(type = "demo-task", fetchVariables = "message")
	public Map<String, Object> handleDemoTask(final ActivatedJob job) {
		LOG.info(
				"Camunda demo worker handled job key={} processInstanceKey={} variables={}",
				job.getKey(),
				job.getProcessInstanceKey(),
				job.getVariablesAsMap());

		return Map.of(
				"workerStatus", "completed",
				"workerCompletedAt", Instant.now().toString());
	}
}
