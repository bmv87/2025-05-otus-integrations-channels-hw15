package ru.otus.hw.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.core.GenericHandler;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.MessageChannels;
import org.springframework.integration.http.dsl.Http;
import org.springframework.messaging.SubscribableChannel;
import ru.otus.hw.models.Wallet;
import ru.otus.hw.processors.FirstWalletTransformer;

@Configuration
@EnableIntegration
public class IntegrationConfig {

    @Value("${integration.url}")
    private String integrationUrl;

    @Autowired
    private GenericHandler<Wallet> walletGenericHandler;

    @Bean
    public IntegrationFlow poorHttpPost() {
        return IntegrationFlow.from(Http.inboundChannelAdapter("/poor")
                        .mappedRequestHeaders("*"))
                .log()
                .transform(Wallet.class, new FirstWalletTransformer())
                .log()
                .channel(poorHttpPubSubChannel())
                .get();
    }

    @Bean
    public IntegrationFlow richHttpPost() {
        return IntegrationFlow.from(Http.inboundChannelAdapter("/rich")
                        .mappedRequestHeaders("*"))
                .log()
                .transform(Wallet.class, source -> source)
                .handle(Wallet.class, walletGenericHandler)
                .log()
                .bridge().nullChannel();
    }

    @Bean
    public SubscribableChannel poorHttpPubSubChannel() {
        return MessageChannels.publishSubscribe("poorHttpPubSubChannel").getObject();
    }

    @Bean
    public SubscribableChannel richHttpPubSubChannel() {
        return MessageChannels.publishSubscribe("richHttpPubSubChannel").getObject();
    }

    @Bean
    public IntegrationFlow subscriberPoor() {
        return IntegrationFlow.from(poorHttpPubSubChannel())
                .log()
                .handle(Http.outboundGateway(integrationUrl)
                        .httpMethod(HttpMethod.POST)
                        .mappedRequestHeaders("!Content-Length"))
                .log()
                .bridge().nullChannel();
    }


    @Bean
    public IntegrationFlow lucky() {
        return f -> f.channel(richHttpPubSubChannel());
    }

    @Bean
    public IntegrationFlow subscriberLucky() {
        return IntegrationFlow.from(richHttpPubSubChannel())
                .log()
                .handle(String.class, (payload, headers) -> {
                    System.out.println(payload);
                    return payload;
                })
                .get();
    }


}
