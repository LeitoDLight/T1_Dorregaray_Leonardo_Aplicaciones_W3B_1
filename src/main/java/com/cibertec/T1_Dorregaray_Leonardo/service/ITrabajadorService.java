package com.cibertec.T1_Dorregaray_Leonardo.service;

import com.cibertec.T1_Dorregaray_Leonardo.model.Trabajador;

import java.util.List;
import java.util.Optional;

public interface ITrabajadorService {

    List<Trabajador> listarTodos();

    List<Trabajador> buscar(String texto);

    Optional<Trabajador> buscarPorId(Long id);

    void guardar(Trabajador trabajador);

    void eliminar(Long id);
}