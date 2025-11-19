package br.com.gs.service;

import br.com.gs.dao.UsuarioDao;
import br.com.gs.model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private final UsuarioDao usuarioDao;

    public AuthService() throws Exception {
        this.usuarioDao = new UsuarioDao();
    }

    public void registrar(Usuario usuario) throws Exception {
        String senhaHash = BCrypt.hashpw(usuario.getSenha(), BCrypt.gensalt());
        usuario.setSenha(senhaHash);

        usuarioDao.cadastrar(usuario);
    }

    public String login(String email, String senha) throws Exception {

        Usuario userDb = usuarioDao.buscarPorEmail(email);

        if (userDb == null) {
            throw new Exception("Email não encontrado");
        }

        if (!BCrypt.checkpw(senha, userDb.getSenha())) {
            throw new Exception("Senha incorreta");
        }

        return TokenService.gerarToken(userDb.getEmail());
    }
}
