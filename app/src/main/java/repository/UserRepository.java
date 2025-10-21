package com.linkgo.repository;

import com.linkgo.model.User;
import java.util.ArrayList;
import java.util.List;

/**
 * UserRepository
 * Responsabilidad: Manejar el almacenamiento temporal de usuarios.
 * (Más adelante se conectará con Firebase)
 */
public class UserRepository {

    private static UserRepository instance;
    private List<User> users;

    private UserRepository() {
        users = new ArrayList<>();
    }

    // 🔹 Singleton
    public static UserRepository getInstance() {
        if (instance == null) {
            instance = new UserRepository();
        }
        return instance;
    }

    // 🔹 Agregar un usuario nuevo
    public void addUser(User user) {
        users.add(user);
    }

    // 🔹 Buscar usuario por correo
    public User getUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    // 🔹 Obtener todos los usuarios
    public List<User> getAllUsers() {
        return users;
    }

    // 🔹 Eliminar usuario
    public void removeUser(User user) {
        users.remove(user);
    }
}
