package com.muebleria.muebleria_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.muebleria.muebleria_api.dto.CotizacionRequestDTO;
import com.muebleria.muebleria_api.dto.CotizacionResponseDTO;
import com.muebleria.muebleria_api.dto.VentaRequestDTO;
import com.muebleria.muebleria_api.model.Mueble;
import com.muebleria.muebleria_api.service.MuebleService;

@RestController
@RequestMapping("/api/muebles")
public class MuebleController {

    @Autowired
    private MuebleService muebleService;

    @PostMapping
    public Mueble crearMueble(@RequestBody Mueble mueble) {
        return muebleService.crearMueble(mueble);
    }

    @GetMapping
    public List<Mueble> listarMuebles() {
        return muebleService.listarMuebles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mueble> obtenerMueblePorId(@PathVariable Long id) {
        return muebleService.obtenerMueblePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mueble> actualizarMueble(@PathVariable Long id, @RequestBody Mueble muebleDetalles) {
        try {
            Mueble muebleActualizado = muebleService.actualizarMueble(id, muebleDetalles);
            return ResponseEntity.ok(muebleActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarMueble(@PathVariable Long id) {
        try {
            muebleService.desactivarMueble(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping("/cotizar")
    public CotizacionResponseDTO cotizar(@RequestBody CotizacionRequestDTO request) {
        return muebleService.cotizarMueble(request);
    }

    @PostMapping("/vender")
    public ResponseEntity<String> vender(@RequestBody VentaRequestDTO request) {
        muebleService.registrarVenta(request);
        return ResponseEntity.ok("Venta registrada exitosamente.");
    }
}