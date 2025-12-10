package com.muebleria.muebleria_api.service;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.muebleria.muebleria_api.dto.CotizacionItemDTO;
import com.muebleria.muebleria_api.dto.CotizacionRequestDTO;
import com.muebleria.muebleria_api.dto.CotizacionResponseDTO;
import com.muebleria.muebleria_api.dto.VentaItemDTO;
import com.muebleria.muebleria_api.dto.VentaRequestDTO;
import com.muebleria.muebleria_api.exception.StockInsuficienteException;
import com.muebleria.muebleria_api.model.EstadoMueble;
import com.muebleria.muebleria_api.model.Mueble;
import com.muebleria.muebleria_api.repository.MuebleRepository;

@ExtendWith(MockitoExtension.class)
public class MuebleServiceImplTest {

    @Mock
    private MuebleRepository muebleRepository;

    @InjectMocks
    private MuebleServiceImpl muebleService;

    @Test
    public void testCrearMueble() {
        Mueble muebleACrear = new Mueble();
        muebleACrear.setNombreMueble("Test Mueble");

        Mockito.when(muebleRepository.save(muebleACrear)).thenReturn(muebleACrear);

        Mueble muebleCreado = muebleService.crearMueble(muebleACrear);

        Assertions.assertNotNull(muebleCreado);
        Assertions.assertEquals("Test Mueble", muebleCreado.getNombreMueble());
        Mockito.verify(muebleRepository, Mockito.times(1)).save(muebleACrear);
    }

    @Test
    public void testActualizarMueble() {
        Mueble muebleOriginal = new Mueble();
        muebleOriginal.setIdMueble(1L);
        muebleOriginal.setNombreMueble("Silla Antigua");

        Mueble detallesActualizados = new Mueble();
        detallesActualizados.setNombreMueble("Silla Nueva");
        detallesActualizados.setPrecioBase(50000);

        Mockito.when(muebleRepository.findById(1L)).thenReturn(Optional.of(muebleOriginal));
        Mockito.when(muebleRepository.save(muebleOriginal)).thenReturn(muebleOriginal);

        Mueble muebleActualizado = muebleService.actualizarMueble(1L, detallesActualizados);

        Assertions.assertNotNull(muebleActualizado);
        Assertions.assertEquals("Silla Nueva", muebleActualizado.getNombreMueble());
        Assertions.assertEquals(50000, muebleActualizado.getPrecioBase());
    }

    @Test
    public void testDesactivarMueble() {
        Mueble muebleActivo = new Mueble();
        muebleActivo.setIdMueble(1L);
        muebleActivo.setEstado(EstadoMueble.ACTIVO);

        Mockito.when(muebleRepository.findById(1L)).thenReturn(Optional.of(muebleActivo));
        
        ArgumentCaptor<Mueble> muebleCaptor = ArgumentCaptor.forClass(Mueble.class);

        muebleService.desactivarMueble(1L);

        Mockito.verify(muebleRepository).save(muebleCaptor.capture());
        Mueble muebleGuardado = muebleCaptor.getValue();
        
        Assertions.assertEquals(EstadoMueble.INACTIVO, muebleGuardado.getEstado());
    }

    @Test
    public void testCotizarMueble_ConVariasVariantes() {
        Mueble muebleBase = new Mueble();
        muebleBase.setIdMueble(1L);
        muebleBase.setNombreMueble("Silla Base");
        muebleBase.setPrecioBase(100000);
        CotizacionItemDTO item = new CotizacionItemDTO();
        item.setMuebleId(1L);
        item.setCantidad(1);
        item.setVariaciones(List.of("BARNIZ_PREMIUM", "COJINES_SEDA", "RUEDAS_REFORZADAS"));

        CotizacionRequestDTO request = new CotizacionRequestDTO();
        request.setItems(List.of(item)); 
        
        Mockito.when(muebleRepository.findById(1L)).thenReturn(Optional.of(muebleBase));

        CotizacionResponseDTO respuesta = muebleService.cotizarMueble(request);

        double precioEsperado = 158000.0;
        Assertions.assertEquals(precioEsperado, respuesta.getPrecioTotal());
    }

    @Test
    public void testRegistrarVenta_ConStockSuficiente() {
        Mueble muebleConStock = new Mueble();
        muebleConStock.setIdMueble(1L);
        muebleConStock.setNombreMueble("Mesa");
        muebleConStock.setStock(10);

        VentaItemDTO itemVenta = new VentaItemDTO();
        itemVenta.setMuebleId(1L);
        itemVenta.setCantidad(3);

        VentaRequestDTO request = new VentaRequestDTO();
        request.setItems(List.of(itemVenta));
        
        Mockito.when(muebleRepository.findById(1L)).thenReturn(Optional.of(muebleConStock));

        Assertions.assertDoesNotThrow(() -> {
            muebleService.registrarVenta(request);
        });

        Assertions.assertEquals(7, muebleConStock.getStock());
        Mockito.verify(muebleRepository, Mockito.times(1)).saveAll(Mockito.any());
    }

    @Test
    public void testRegistrarVenta_ConStockInsuficiente_DebeLanzarExcepcion() {
        Mueble mueblePocoStock = new Mueble();
        mueblePocoStock.setIdMueble(1L);
        mueblePocoStock.setNombreMueble("Sillón");
        mueblePocoStock.setStock(5);

        VentaItemDTO itemVenta = new VentaItemDTO();
        itemVenta.setMuebleId(1L);
        itemVenta.setCantidad(6); 

        VentaRequestDTO request = new VentaRequestDTO();
        request.setItems(List.of(itemVenta));

        Mockito.when(muebleRepository.findById(1L)).thenReturn(Optional.of(mueblePocoStock));

        Assertions.assertThrows(StockInsuficienteException.class, () -> {
            muebleService.registrarVenta(request);
        });

        Assertions.assertEquals(5, mueblePocoStock.getStock()); 
        Mockito.verify(muebleRepository, Mockito.never()).saveAll(Mockito.any());
    }
}