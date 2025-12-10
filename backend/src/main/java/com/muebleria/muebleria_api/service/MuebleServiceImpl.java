package com.muebleria.muebleria_api.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.muebleria.muebleria_api.dto.CotizacionItemDTO;
import com.muebleria.muebleria_api.dto.CotizacionRequestDTO;
import com.muebleria.muebleria_api.dto.CotizacionResponseDTO;
import com.muebleria.muebleria_api.dto.VentaItemDTO;
import com.muebleria.muebleria_api.dto.VentaRequestDTO;
import com.muebleria.muebleria_api.exception.StockInsuficienteException;
import com.muebleria.muebleria_api.model.EstadoMueble;
import com.muebleria.muebleria_api.model.Mueble;
import com.muebleria.muebleria_api.repository.MuebleRepository;
import com.muebleria.muebleria_api.service.decorator.BarnizPremiumDecorator;
import com.muebleria.muebleria_api.service.decorator.CojinesSedaDecorator;
import com.muebleria.muebleria_api.service.decorator.Cotizable;
import com.muebleria.muebleria_api.service.decorator.GrabadoPersonalizadoDecorator;
import com.muebleria.muebleria_api.service.decorator.MuebleBaseCotizable;
import com.muebleria.muebleria_api.service.decorator.RuedasReforzadasDecorator;
import com.muebleria.muebleria_api.service.decorator.ServicioArmadoDecorator;

@Service
public class MuebleServiceImpl implements MuebleService {

    @Autowired
    private MuebleRepository muebleRepository;

    @Override
    public Mueble crearMueble(Mueble mueble) {
        return muebleRepository.save(mueble);
    }

    @Override
    public List<Mueble> listarMuebles() {
        return muebleRepository.findAll();
    }

    @Override
    public Optional<Mueble> obtenerMueblePorId(Long id) {
        return muebleRepository.findById(id);
    }

    @Override
    public Mueble actualizarMueble(Long id, Mueble muebleDetalles) {
        Mueble mueble = muebleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mueble no encontrado con ID: " + id));

        mueble.setNombreMueble(muebleDetalles.getNombreMueble());
        mueble.setTipo(muebleDetalles.getTipo());
        mueble.setPrecioBase(muebleDetalles.getPrecioBase());
        mueble.setStock(muebleDetalles.getStock());
        mueble.setEstado(muebleDetalles.getEstado());
        mueble.setTamanio(muebleDetalles.getTamanio());
        mueble.setMaterial(muebleDetalles.getMaterial());

        return muebleRepository.save(mueble);
    }

    @Override
    public void desactivarMueble(Long id) {
        Mueble mueble = muebleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mueble no encontrado con ID: " + id));
        mueble.setEstado(EstadoMueble.INACTIVO);
        muebleRepository.save(mueble);
    }

    @Override
    public CotizacionResponseDTO cotizarMueble(CotizacionRequestDTO request) {
        double precioTotalCotizacion = 0;
        StringBuilder descripcionGlobal = new StringBuilder();

        for (CotizacionItemDTO item : request.getItems()) {
            Mueble muebleBase = muebleRepository.findById(item.getMuebleId())
                    .orElseThrow(() -> new RuntimeException("Mueble ID " + item.getMuebleId() + " no encontrado"));

            Cotizable muebleCotizable = new MuebleBaseCotizable(muebleBase);

            if (item.getVariaciones() != null) {
                for (String variacion : item.getVariaciones()) {
                    switch (variacion.toUpperCase()) {
                        case "BARNIZ_PREMIUM": muebleCotizable = new BarnizPremiumDecorator(muebleCotizable); break;
                        case "COJINES_SEDA": muebleCotizable = new CojinesSedaDecorator(muebleCotizable); break;
                        case "RUEDAS_REFORZADAS": muebleCotizable = new RuedasReforzadasDecorator(muebleCotizable); break;
                        case "GRABADO_PERSONALIZADO": muebleCotizable = new GrabadoPersonalizadoDecorator(muebleCotizable); break;
                        case "SERVICIO_ARMADO": muebleCotizable = new ServicioArmadoDecorator(muebleCotizable); break;
                    }
                }
            }

            double subtotalItem = muebleCotizable.getPrecio() * item.getCantidad();
            precioTotalCotizacion += subtotalItem;

            descripcionGlobal.append(item.getCantidad())
                             .append("x ")
                             .append(muebleCotizable.getDescripcion())
                             .append(" ($").append(subtotalItem).append(")\n");
        }

        return new CotizacionResponseDTO(descripcionGlobal.toString(), precioTotalCotizacion);
    }

    @Override
    @Transactional
    public void registrarVenta(VentaRequestDTO request) {

        Map<Long, Integer> demandaTotalPorMueble = new HashMap<>();

        for (VentaItemDTO item : request.getItems()) {
            demandaTotalPorMueble.merge(item.getMuebleId(), item.getCantidad(), Integer::sum);
        }

        List<Mueble> mueblesAActualizar = new ArrayList<>();

        for (Map.Entry<Long, Integer> entry : demandaTotalPorMueble.entrySet()) {
            Long muebleId = entry.getKey();
            Integer cantidadTotalRequerida = entry.getValue();

            Mueble mueble = muebleRepository.findById(muebleId)
                    .orElseThrow(() -> new RuntimeException("Mueble no encontrado con ID: " + muebleId));

            if (mueble.getStock() < cantidadTotalRequerida) {
                throw new StockInsuficienteException(
                    "Stock insuficiente para: " + mueble.getNombreMueble() + 
                    ". Total Solicitado: " + cantidadTotalRequerida + 
                    ", Disponible: " + mueble.getStock()
                );
            }
            mueble.setStock(mueble.getStock() - cantidadTotalRequerida);
            mueblesAActualizar.add(mueble);
        }
        muebleRepository.saveAll(mueblesAActualizar);
    }
}