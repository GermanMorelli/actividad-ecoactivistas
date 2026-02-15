/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import daos.ClienteDAO;
import daos.IClienteDAO;
import models.Cliente;

/**
 *
 * @author LABORATORIOS
 */
public class ClienteController implements IClienteController {
    
    private final IClienteDAO clienteDAO;
    
    public ClienteController(){
        this.clienteDAO = new ClienteDAO();
    }
    
    @Override
public boolean agregar(String nombre, String direccion, String telefonos) {
    
    if (nombre == null || nombre.trim().isEmpty()) {
        return false;
    }
    if (direccion == null || direccion.trim().isEmpty()) {
        return false;
    }
    if (telefonos == null || telefonos.trim().isEmpty()) {
        return false;
    }

    Cliente cliente = new Cliente(0, nombre, direccion, telefonos);
    
    return this.clienteDAO.insertar(cliente);  // ✅ Ahora sí retorna el resultado real
}

    
}
