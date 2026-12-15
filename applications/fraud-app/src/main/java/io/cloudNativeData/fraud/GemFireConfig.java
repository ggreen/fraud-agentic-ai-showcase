package io.cloudNativeData.fraud;

import io.cloudNativeData.fraud.domains.Activity;
import io.cloudNativeData.fraud.domains.Alert;
import lombok.extern.slf4j.Slf4j;
import org.apache.geode.cache.DataPolicy;
import org.apache.geode.cache.client.ClientCache;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.data.gemfire.client.ClientRegionFactoryBean;
import org.springframework.data.gemfire.config.annotation.ClientCacheApplication;
import org.springframework.data.gemfire.config.annotation.EnableSecurity;

@Configuration
@ClientCacheApplication(subscriptionEnabled = true, readyForEvents = true)
@EnableSecurity
@Slf4j
public class GemFireConfig {
    public GemFireConfig(Environment environment) {
        log.info("GemFireConfig");
    }

    @Bean("Alert")
    ClientRegionFactoryBean<String, Alert> alert(ClientCache cache) {
        var regionBean = new ClientRegionFactoryBean<String, Alert>();
        regionBean.setCache(cache);
        regionBean.setName("Alert");
        regionBean.setDataPolicy(DataPolicy.EMPTY);
        return regionBean;
    }

    @Bean("Activity")
    ClientRegionFactoryBean<String, Activity> activity(ClientCache cache) {
        var regionBean = new ClientRegionFactoryBean<String, Activity>();
        regionBean.setCache(cache);
        regionBean.setName("Activity");
        regionBean.setDataPolicy(DataPolicy.EMPTY);
        return regionBean;
    }

    @Bean("SearchResults")
    ClientRegionFactoryBean<String, String> searchResults(ClientCache cache) {
        var regionBean = new ClientRegionFactoryBean<String, String>();
        regionBean.setCache(cache);
        regionBean.setName("SearchResults");
        regionBean.setDataPolicy(DataPolicy.EMPTY);
        return regionBean;
    }

}

