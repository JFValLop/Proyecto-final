/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Modelo.User;
import Dao.UserDao;
import java.io.IOException;


/**
 *
 * @author juanf
 */
public class UserController {
    
    UserDao dao = new UserDao();

    public UserController() throws IOException {
        this.dao = new UserDao();
    }
    
    public boolean consultarusuario(User u){
        return dao.loginUsuario(u.getUsername(), u.getPassword());
    }
    
    
    
}
