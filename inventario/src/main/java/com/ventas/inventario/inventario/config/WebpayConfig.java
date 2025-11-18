package com.ventas.inventario.inventario.config;

import cl.transbank.webpay.webpayplus.WebpayPlus;
import cl.transbank.common.IntegrationType;

import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

@Configuration
public class WebpayConfig {

    @PostConstruct
    public void init() {
        WebpayPlus.configureForIntegration("597055555532", "YOUR_API_KEY");

        // WebpayPlus.Configuration.setCommerceCode("597055555532"); // código de
        // comercio de pruebas
        // WebpayPlus.Configuration.setApiKey("YOUR_API_KEY"); // clave de integración
        // WebpayPlus.Configuration.setIntegrationType(IntegrationType.TEST); // o LIVE
    }

}
