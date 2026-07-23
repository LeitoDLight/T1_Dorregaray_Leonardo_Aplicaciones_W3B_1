package com.cibertec.T1_Dorregaray_Leonardo.service.implementations;

import com.cibertec.T1_Dorregaray_Leonardo.model.Trabajador;
import com.cibertec.T1_Dorregaray_Leonardo.service.ITrabajadorService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TrabajadorService implements ITrabajadorService {

    private final List<Trabajador> trabajadores = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(0);

    @PostConstruct
    public void cargarDatosIniciales() {
        guardar(Trabajador.builder().nombres("Leonardo").apellidos("Dorregaray").cargo("Analista").salario(3200.0).estado("Activo").build());
        guardar(Trabajador.builder().nombres("Luis").apellidos("Chavez").cargo("Developer").salario(3800.0).estado("Activo").build());
        guardar(Trabajador.builder().nombres("Maria").apellidos("Flores").cargo("Diseñadora").salario(2900.0).estado("Inactivo").build());
        guardar(Trabajador.builder().nombres("Steven").apellidos("Huamani").cargo("Jefe de Proyecto").salario(5200.0).estado("Activo").build());
        guardar(Trabajador.builder().nombres("Luis").apellidos("Vasquez").cargo("Soporte").salario(2400.0).estado("Inactivo").build());
    }

    @Override
    public List<Trabajador> listarTodos() {
        return trabajadores;
    }

    @Override
    public List<Trabajador> buscar(String texto) {

        //Le coloque el trim porque si lo colocaba un espacio despues de buscar no lo encontraba, epa , no olvidar el trim

        if (texto == null || texto.trim().isBlank()) {
            return trabajadores;
        }
        String valor = texto.trim().toLowerCase();
        List<Trabajador> resultado = new ArrayList<>();
        for (Trabajador t : trabajadores) {
            if (t.getNombres().toLowerCase().contains(valor)
                    || t.getApellidos().toLowerCase().contains(valor)
                    || t.getCargo().toLowerCase().contains(valor)) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    @Override
    public Optional<Trabajador> buscarPorId(Long id) {
        return trabajadores.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    @Override
    public void guardar(Trabajador trabajador) {
        if (trabajador.getId() == null) {
            trabajador.setId(contadorId.incrementAndGet());
            trabajadores.add(trabajador);
        } else {
            buscarPorId(trabajador.getId()).ifPresent(existente -> {
                existente.setNombres(trabajador.getNombres());
                existente.setApellidos(trabajador.getApellidos());
                existente.setCargo(trabajador.getCargo());
                existente.setSalario(trabajador.getSalario());
                existente.setEstado(trabajador.getEstado());
            });
        }
    }

    @Override
    public void eliminar(Long id) {
        trabajadores.removeIf(t -> t.getId().equals(id));
    }
}