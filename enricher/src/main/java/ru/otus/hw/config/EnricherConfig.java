package ru.otus.hw.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.http.dsl.Http;
import ru.otus.hw.models.Wallet;
import ru.otus.hw.processors.SecondWalletTransformer;


@Configuration
@EnableIntegration
public class EnricherConfig {

    @Value("${integration.url}")
    private String integrationUrl;


    @Bean
    public IntegrationFlow poorHttpPost() {
        return IntegrationFlow.from(Http.inboundChannelAdapter("/enrich")
                        .mappedRequestHeaders("*")
                )
                .log()
                .transform(Wallet.class, new SecondWalletTransformer())
                .log()
                .handle(Http.outboundGateway(integrationUrl)
                        .httpMethod(HttpMethod.POST)
                        .mappedRequestHeaders("!Content-Length"))
                .bridge().nullChannel();

    }
}
