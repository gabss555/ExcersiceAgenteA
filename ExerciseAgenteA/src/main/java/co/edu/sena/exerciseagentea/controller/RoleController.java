package co.edu.sena.exerciseagentea.controller;


import co.edu.sena.exerciseagentea.controller.IRoleController;
import co.edu.sena.exerciseagentea.model.Role;
import co.edu.sena.exerciseagentea.persistence.RolFacade;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 * Fecha: 11/12/2026
 * @autora gabriela isaziga garcia
 * Objetivo: controlador rol
 */
public class RoleController implements IRoleController{

    private RolFacade rolefacade = new RolFacade();
    
    @Override
    public Role find(int id) throws Exception {
         if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return rolefacade.find(id);
    }

    @Override
    public List<Role> findAll() throws Exception {
        return rolefacade.findAll();
    }    
}
