package com.ventas.inventario.inventario.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.ventas.inventario.inventario.dto.VentaDTO;
import com.ventas.inventario.inventario.dto.VentaRequest;
import com.ventas.inventario.inventario.model.Venta;
import com.ventas.inventario.inventario.service.VentaService;
import com.ventas.inventario.inventario.service.WebpayService;

import ch.qos.logback.classic.Logger;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCreateResponse;
import cl.transbank.webpay.webpayplus.WebpayPlus;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCommitResponse;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @Autowired
    private WebpayService webpayService;

    @PostMapping(path = "/nueva", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @CrossOrigin(origins = "*")
    public ResponseEntity<Venta> registrarVenta(@RequestBody VentaRequest request) {
        System.out.println("RESGISTRA VENTA");
        try {
            Venta venta = ventaService.registrarVenta(request);
            return ResponseEntity.ok(venta);
        } catch (RuntimeException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping(path = "/all", produces = "application/json")
    @CrossOrigin(origins = "*")
    public List<Venta> listar() {
        return ventaService.listarVentas();
    }

    @PostMapping("/pagar/{id}")
    @CrossOrigin(origins = "*")
    public ResponseEntity<?> iniciarPago(@PathVariable Long id) {
        System.out.println("PAGAR");
        Optional<Venta> ventaOpt = ventaService.buscarPorId(id);
        System.out.println("OBTUVO VENTA: " + ventaOpt.isEmpty());
        if (ventaOpt.isEmpty())
            return ResponseEntity.notFound().build();

        Venta venta = ventaOpt.get();
        System.out.println("VENTA" + venta.getId());
        try {
            System.out.println("ANTES DE CREAR TRANSACCION");
            WebpayPlusTransactionCreateResponse response = webpayService.crearTransaccion(venta);
            System.out.println("CREO TRANSACCION");
            venta.setTokenWebpay(response.getToken());
            venta.setEstadoPago("PENDIENTE");
            System.out.println("ANTES DE GUARDAR VENTA");
            ventaService.guardar(venta);
            System.out.println("GUARDO VENTA");

            // Redirige al formulario de Webpay
            String url = response.getUrl() + "?token_ws=" + response.getToken();
            System.out.println("URL: " + url);
            return ResponseEntity.ok(Map.of("url", url));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al iniciar pago");
        }
    }

    @PostMapping("/confirmacion-webpay")
    @CrossOrigin(origins = "*")
    public ResponseEntity<?> confirmarPago(@RequestParam("token_ws") String tokenWs) {
        try {
            WebpayPlusTransactionCommitResponse response = new WebpayPlus.Transaction().commit(tokenWs);
            Venta venta = ventaService.buscarPorToken(tokenWs);
            if (venta == null)
                return ResponseEntity.notFound().build();

            venta.setEstadoPago("PAGADO");
            ventaService.guardar(venta);

            return ResponseEntity.ok("Pago exitoso");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al confirmar pago");
        }
    }
}
