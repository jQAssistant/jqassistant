package com.buschmais.jqassistant.commandline.test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.buschmais.jqassistant.core.runtime.api.metrics.MeterRegistryFactory;

import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies metrics using Prometheus Pushgateway
 */
@EnabledOnOs(OS.LINUX)
@Testcontainers
class MetricsIT extends AbstractCLIIT {

    public static final int PUSHGATEWAY_PORT = 9091;

    @Container
    public static GenericContainer<?> pushgatewayContainer = new GenericContainer<>("prom/pushgateway:v1").withExposedPorts(PUSHGATEWAY_PORT)
        .waitingFor(Wait.forHttp("/-/ready")
            .forPort(PUSHGATEWAY_PORT));

    @DistributionTest
    void metrics() throws IOException, InterruptedException {
        String pushgatewayAddress = "localhost:" + pushgatewayContainer.getMappedPort(PUSHGATEWAY_PORT);
        String[] args = new String[] { "analyze", "-D", "jqassistant.analyze.rule.directory=" + RULES_DIRECTORY, "-D",
            "jqassistant.metrics.prometheus.pushgateway.address=" + pushgatewayAddress };
        // Expecting exit code 2 for a constraint violation
        assertThat(execute(args).getExitCode()).isEqualTo(2);

        HttpRequest request = HttpRequest.newBuilder(URI.create("http://" + pushgatewayAddress + "/metrics"))
            .build();
        HttpResponse<String> response = HttpClient.newHttpClient()
            .send(request, HttpResponse.BodyHandlers.ofString());
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body()).contains(MeterRegistryFactory.METER_JQASSISTANT_DISTRIBUTION);
    }

}
