package co.edu.sena.exerciseagentea.controller;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import co.edu.sena.exerciseagentea.controller.IUserController;
import co.edu.sena.exerciseagentea.model.User;
import co.edu.sena.exerciseagentea.persistence.JPAUtil;
import co.edu.sena.exerciseagentea.persistence.UserFacade;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;


/**
 * Fecha: 11/12/2026
 * @author Gabriela Isaziga Garcia
 * Objetivo: controlador usuario
 */
public class UserController implements IUserController {
    private UserFacade userFacade = new UserFacade();    

    @Override
    public void insert(User user) throws Exception {
        if(user == null)
        {
            throw new Exception("El usuario está vacío");
        }
        
        if(user.getDocument() == 0)
        {
            throw new Exception("El documento es obligatorio");
        }
        
        if("".equals(user.getFullname()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        if("".equals(user.getEmail()))
        {
            throw new Exception("El correo es obligatorio");
        }
        
        if("".equals(user.getPassword()))
        {
            throw new Exception("El estado es obligatorio");
        }
        
        if(user.getRoleId() == null)
        {
            throw new Exception("El rol es obligatorio");
        }
        
        userFacade.create(user);
    }

    @Override
    public void update(User user) throws Exception {
        if(user == null)
        {
            throw new Exception("El usuario está vacío");
        }
        
        if(user.getDocument() == 0)
        {
            throw new Exception("El documento es obligatorio");
        }
        
        if("".equals(user.getFullname()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        if("".equals(user.getEmail()))
        {
            throw new Exception("El correo es obligatorio");
        }
        
        if("".equals(user.getPassword()))
        {
            throw new Exception("El estado es obligatorio");
        }
        
        if(user.getRoleId() == null)
        {
            throw new Exception("El rol es obligatorio");
        }
        
        //verificar existencia antes de actualizar
        User userExist = find(user.getId());
        if(userExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        userFacade.edit(user);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        //verificar existencia de la linea a eliminar
        User userExist = find(id);
        if(userExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        userFacade.remove(userExist);
    }

    @Override
    public User find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El id es obligatorio");
        }
        
        return userFacade.find(id);
    }

    @Override
    public List<User> findAll() throws Exception {
        return userFacade.findAll();
    }
        public User login(long document, String password)
    {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            Query query = em.createQuery("select u from User u where u.document = :document and u.password = :password")
                    .setParameter("document", document)
                    .setParameter("password", password);
            return (User) query.getSingleResult();
        } catch (NoResultException e){
            return null;
        }
    }
    
}