package com.muebleria.muebleria_api.service;

import java.util.List;
import java.util.Optional;

import com.muebleria.muebleria_api.dto.CotizacionRequestDTO;
import com.muebleria.muebleria_api.dto.CotizacionResponseDTO;
import com.muebleria.muebleria_api.dto.VentaRequestDTO;
import com.muebleria.muebleria_api.model.Mueble;


public interface MuebleService {


    Mueble crearMueble(Mueble mueble);
    List<Mueble> listarMuebles();

    Optional<Mueble> obtenerMueblePorId(Long id);
    Mueble actualizarMueble(Long id, Mueble muebleDetalles);
    void desactivarMueble(Long id);

    CotizacionResponseDTO cotizarMueble(CotizacionRequestDTO request);
    void registrarVenta(VentaRequestDTO request);
}