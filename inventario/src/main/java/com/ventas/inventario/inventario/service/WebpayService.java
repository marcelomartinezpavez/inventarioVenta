package com.ventas.inventario.inventario.service;

import com.ventas.inventario.inventario.model.Venta;

import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCreateResponse;

public interface WebpayService {
    WebpayPlusTransactionCreateResponse crearTransaccion(Venta venta) throws Exception;
}
