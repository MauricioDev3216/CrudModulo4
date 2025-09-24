package br.ulbra.controller;

import br.ulbra.model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioController {

    private List<Usuario> usuarios = new ArrayList<>();

   
    public List<Usuario> listar() {
        return usuarios;
    }

    
    public void salvar(Usuario u) {
        usuarios.add(u);
    }

    
    public void atualizar(Usuario u) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == u.getId()) {
                usuarios.set(i, u);
                break;
            }
        }
    }

    
    public void remover(int id) {
        usuarios.removeIf(user -> user.getId() == id);
    }
}
