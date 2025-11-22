/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tusistema.visitas.dao;
import com.tusistema.visitas.model.usuario;
import java.util.List;

public interface UsuarioDAO {

    // 1. Guardar o actualizar un usuario (para crear y editar)
    usuario save(usuario usuario);
    
    // 2. Buscar un usuario por su ID
    usuario findById(Long id);
    
    // 3. Buscar un usuario por su email (CRÍTICO para el login)
    usuario findByEmail(String email);
    
    // 4. Obtener todos los usuarios
    List<usuario> findAll();
    
    // 5. Eliminar un usuario (o, mejor, desactivarlo)
    void delete(Long id);
}