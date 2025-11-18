package com.ventas.inventario.inventario.service.impl;

import org.springframework.stereotype.Service;

import com.ventas.inventario.inventario.model.Venta;
import com.ventas.inventario.inventario.service.WebpayService;

import cl.transbank.webpay.webpayplus.WebpayPlus;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCreateResponse;

@Service
public class WebpayServiceImpl implements WebpayService {

    public WebpayPlusTransactionCreateResponse crearTransaccion(Venta venta) throws Exception {
        String returnUrl = "https://tusitio.cl/api/ventas/confirmacion-webpay";
        return new WebpayPlus.Transaction().create(
                "orden-" + venta.getId(),
                "session-" + venta.getId(),
                venta.getTotal(), // monto
                returnUrl);
    }

}
