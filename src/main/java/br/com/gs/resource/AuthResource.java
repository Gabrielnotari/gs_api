package br.com.gs.resource;

import br.com.gs.model.Usuario;
import br.com.gs.service.AuthService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    private final AuthService authService;

    public AuthResource() throws Exception {
        this.authService = new AuthService();
    }

    @POST
    @Path("/register")
    public Response registrar(Usuario usuario) {
        try {
            authService.registrar(usuario);
            return Response.ok("{\"msg\": \"Usuário cadastrado com sucesso\"}").build();
        } catch (Exception e) {
            return Response.status(500).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }

    @POST
    @Path("/login")
    public Response login(Usuario usuario) {
        try {
            String token = authService.login(usuario.getEmail(), usuario.getSenha());
            return Response.ok("{\"token\": \"" + token + "\"}").build();
        } catch (Exception e) {
            return Response.status(401).entity("{\"error\": \"" + e.getMessage() + "\"}").build();
        }
    }
}
