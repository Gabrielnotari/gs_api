package br.com.gs.security;

import br.com.gs.service.TokenService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

@Provider
public class AuthFilter implements ContainerRequestFilter {

    @Override
    public void filter(ContainerRequestContext requestContext) {

        String path = requestContext.getUriInfo().getPath();
        String authHeader = requestContext.getHeaderString("Authorization");

        System.out.println(">>> PATH = " + path);
        System.out.println(">>> AUTH RECEBIDO = " + authHeader);
        System.out.println(">>> HEADERS = " + requestContext.getHeaders());

        // ROTAS LIBERADAS
        if (path.equals("auth/login") || path.equals("auth/register") || path.startsWith("auth/")) {
            return;
        }

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            requestContext.abortWith(Response.status(401)
                    .entity("{\"error\": \"Token ausente\"}")
                    .build());
            return;
        }

        String token = authHeader.substring("Bearer ".length()).trim();

        if (token.isEmpty()) {
            requestContext.abortWith(Response.status(401)
                    .entity("{\"error\": \"Token inválido\"}")
                    .build());
            return;
        }

        String email = TokenService.validarToken(token);

        if (email == null) {
            requestContext.abortWith(Response.status(401)
                    .entity("{\"error\": \"Token inválido ou expirado\"}")
                    .build());
        }
    }
}
