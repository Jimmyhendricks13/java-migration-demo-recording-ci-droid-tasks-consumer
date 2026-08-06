package com.societegenerale.cidroid.tasks.consumer.infrastructure.bitbucket.config;

import com.societegenerale.cidroid.tasks.consumer.infrastructure.bitbucket.SourceControlApiAccessKeyInterceptor;
import feign.Client;
import feign.Logger;
import feign.RequestInterceptor;
import feign.hc5.ApacheHttp5Client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

/**
 * Feign specific beans, living in the Feign client child context only : it must not be picked up by component scan,
 * otherwise the child context would try to instantiate the Feign clients themselves.
 */
public class BitBucketFeignConfig {

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    RequestInterceptor sourceControlApiAccessKeyInterceptor(@Value("${source-control.apiToken:#{null}}") String apiToken) {
        return new SourceControlApiAccessKeyInterceptor(apiToken);
    }

    /**
     * adding an ApacheHttp5Client to enable PATCH requests with Feign
     */
    @Bean
    Client apacheHttpClient() {
        return new ApacheHttp5Client();
    }
}
