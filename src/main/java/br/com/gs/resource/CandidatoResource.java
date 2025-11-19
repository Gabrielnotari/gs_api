package br.com.gs.resource;

import br.com.gs.dao.CandidatoDao;
import br.com.gs.exception.EntidadeNaoEcontradaException;
import br.com.gs.model.Candidato;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.sql.SQLException;
import java.util.List;

@Path("candidatos")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CandidatoResource {

    private CandidatoDao candidatoDao;

    public CandidatoResource() throws SQLException {
        candidatoDao = new CandidatoDao();
    }

    @POST
    public Response cadastrar(Candidato candidato, @Context UriInfo uriInfo) throws SQLException {
        candidatoDao.cadastrar(candidato);
        UriBuilder uri = uriInfo.getAbsolutePathBuilder();
        uri.path(String.valueOf(candidato.getId()));
        return Response.created(uri.build()).entity(candidato).build();
    }

    @GET
    public List<Candidato> listar() throws SQLException {
        return candidatoDao.listar();
    }

    @GET
    @Path("{id}")
    public Response buscarPorId(@PathParam("id") int id) throws SQLException {
        try {
            Candidato candidato = candidatoDao.pesquisar(id);
            return Response.ok(candidato).build();
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @PUT
    @Path("{id}")
    public Response atualizar(@PathParam("id") int id, Candidato candidato) throws SQLException {
        candidato.setId(id);
        try {
            candidatoDao.atualizar(candidato);
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok().entity(candidato).build();
    }

    @PATCH
    @Path("{id}")
    public Response atualizarParcial(@PathParam("id") int id, Candidato candidatoParcial) throws SQLException {
        try {
            Candidato candidatoExistente = candidatoDao.pesquisar(id);
            if (candidatoParcial.getNome() != null) {
                candidatoExistente.setNome(candidatoParcial.getNome());
            }
            if (candidatoParcial.getTelefone() != null) {
                candidatoExistente.setTelefone(candidatoParcial.getTelefone());
            }
            if (candidatoParcial.getEmail() != null) {
                candidatoExistente.setEmail(candidatoParcial.getEmail());
            }
            if (candidatoParcial.getFormacao() != null) {
                candidatoExistente.setFormacao(candidatoParcial.getFormacao());
            }
            candidatoDao.atualizar(candidatoExistente);
            return Response.ok(candidatoExistente).build();
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response remover(@PathParam("id") int id) throws SQLException {
        try {
            candidatoDao.remover(id);
            return Response.noContent().build();
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}