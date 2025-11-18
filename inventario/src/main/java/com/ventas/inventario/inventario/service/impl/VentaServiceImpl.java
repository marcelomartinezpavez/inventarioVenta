package com.ventas.inventario.inventario.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ventas.inventario.inventario.dto.VentaDTO;
import com.ventas.inventario.inventario.dto.VentaRequest;
import com.ventas.inventario.inventario.model.DetalleVenta;
import com.ventas.inventario.inventario.model.Producto;
import com.ventas.inventario.inventario.model.Venta;
import com.ventas.inventario.inventario.repository.ProductoRepository;
import com.ventas.inventario.inventario.repository.VentaRepository;
import com.ventas.inventario.inventario.service.VentaService;

import jakarta.transaction.Transactional;

@Service
public class VentaServiceImpl implements VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Transactional
    public Venta registrarVenta(VentaRequest request) {
        Venta venta = new Venta();
        try {
            System.out.println("service");

            venta.setFechaVenta(LocalDateTime.now());
            venta.setTotal(request.getTotal());

            List<DetalleVenta> detalles = new ArrayList<>();
            System.out.println("Antes del for");
            for (VentaDTO item : request.getItems()) {
                Producto producto = productoRepository.findById(item.getProductoId())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

                // Validar stock
                if (producto.getStock() < item.getCantidad()) {
                    throw new RuntimeException("Stock insuficiente para " + producto.getNombre());
                }

                // Actualizar stock
                producto.setStock((producto.getStock() - item.getCantidad()));

                productoRepository.save(producto);

                // Crear detalle
                DetalleVenta detalle = new DetalleVenta();
                detalle.setVenta(venta);
                detalle.setProducto(producto);
                detalle.setCantidad(item.getCantidad());
                detalle.setPrecioUnitario(producto.getPrecio()); // precio dinámico según unidad/kilo
                detalle.setSubtotal(detalle.getCantidad() * detalle.getPrecioUnitario());

                detalles.add(detalle);
            }

            venta.setDetalles(detalles);

            return ventaRepository.save(venta);
        } catch (Exception e) {
            System.out.println("CATCH");
            System.out.println(e.getMessage());

            e.printStackTrace();

        }
        return venta;
    }

    public List<Venta> listarVentas() {
        List<Venta> ventasResponseList = ventaRepository.findAll();
        List<Venta> response = new ArrayList<Venta>();
        for (int i = 0; i < ventasResponseList.size(); i++) {
            Venta v = ventasResponseList.get(i);
            Venta vResponse = new Venta();
            vResponse.setTotal(v.getTotal());
            vResponse.setFechaVenta(v.getFechaVenta());

            List<DetalleVenta> detalleVentasList = v.getDetalles();

            List<DetalleVenta> detalleVentasListResp = new ArrayList<DetalleVenta>();

            for (int j = 0; j < detalleVentasList.size(); j++) {

                DetalleVenta detallesResp = new DetalleVenta();

                DetalleVenta dv = detalleVentasList.get(j);
                detallesResp.setCantidad(dv.getCantidad());
                detallesResp.setId(dv.getId());
                detallesResp.setPrecioUnitario(dv.getPrecioUnitario());
                detallesResp.setSubtotal(dv.getSubtotal());
                Producto productoResp = new Producto();
                productoResp.setId(dv.getProducto().getId());
                productoResp.setCategoria(dv.getProducto().getCategoria());
                productoResp.setDescripcion(dv.getProducto().getDescripcion());
                productoResp.setNombre(dv.getProducto().getNombre());
                productoResp.setPrecio(dv.getProducto().getPrecio());
                productoResp.setStock(dv.getProducto().getStock());
                productoResp.setUnidadMedida(dv.getProducto().getUnidadMedida());
                detallesResp.setProducto(productoResp);
                Venta ventaResp = new Venta();
                ventaResp.setId(dv.getVenta().getId());
                ventaResp.setFechaVenta(dv.getVenta().getFechaVenta());
                ventaResp.setTotal(dv.getVenta().getTotal());
                detallesResp.setVenta(ventaResp);
                detalleVentasListResp.add(detallesResp);

            }
            vResponse.setDetalles(detalleVentasListResp);
            response.add(vResponse);
        }
        return response;
    }

    public Optional<Venta> buscarPorId(Long id) {
        return ventaRepository.findById(id);
    }

    public Venta buscarPorToken(String token) {
        return ventaRepository.findByTokenWebpay(token);
    }

    public void guardar(Venta venta) {
        ventaRepository.save(venta);
    }

}
