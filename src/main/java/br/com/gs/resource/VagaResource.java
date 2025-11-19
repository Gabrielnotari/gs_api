package br.com.gs.resource;

import br.com.gs.dao.VagaDao;
import br.com.gs.exception.EntidadeNaoEcontradaException;
import br.com.gs.model.Vaga;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.sql.SQLException;
import java.util.List;

@Path("vagas")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class VagaResource {

    private VagaDao vagaDao;

    public VagaResource() throws SQLException {
        vagaDao = new VagaDao();
    }

    @POST
    public Response cadastrar(Vaga vaga, @Context UriInfo uriInfo) throws SQLException {
        vagaDao.cadastrar(vaga);
        UriBuilder uri = uriInfo.getAbsolutePathBuilder();
        uri.path(String.valueOf(vaga.getId()));
        return Response.created(uri.build()).entity(vaga).build();
    }

    @GET
    public List<Vaga> listar() throws SQLException {
        return vagaDao.listar();
    }

    @GET
    @Path("{id}")
    public Response buscarPorId(@PathParam("id") int id) throws SQLException {
        try {
            Vaga vaga = vagaDao.pesquisar(id);
            return Response.ok(vaga).build();
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @PUT
    @Path("{id}")
    public Response atualizar(@PathParam("id") int id, Vaga vaga) throws SQLException {
        vaga.setId(id);
        try {
            vagaDao.atualizar(vaga);
            return Response.ok(vaga).build();
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @PATCH
    @Path("{id}")
    public Response atualizarParcial(@PathParam("id") int id, Vaga vagaParcial) throws SQLException {
        try {
            Vaga vagaExistente = vagaDao.pesquisar(id);

            if (vagaParcial.getTituloVaga() != null) {
                vagaExistente.setTituloVaga(vagaParcial.getTituloVaga());
            }
            if (vagaParcial.getArea() != null) {
                vagaExistente.setArea(vagaParcial.getArea());
            }
            if (vagaParcial.getSenioridade() != null) {
                vagaExistente.setSenioridade(vagaParcial.getSenioridade());
            }
            if (vagaParcial.getAnosExperiencia() != 0) {
                vagaExistente.setAnosExperiencia(vagaParcial.getAnosExperiencia());
            }
            if (vagaParcial.getSalario() != null) {
                vagaExistente.setSalario(vagaParcial.getSalario());
            }
            if (vagaParcial.getStatus() != null) {
                vagaExistente.setStatus(vagaParcial.getStatus());
            }
            if (vagaParcial.getDescricaoVaga() != null) {
                vagaExistente.setDescricaoVaga(vagaParcial.getDescricaoVaga());
            }

            vagaDao.atualizar(vagaExistente);
            return Response.ok(vagaExistente).build();

        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @DELETE
    @Path("{id}")
    public Response remover(@PathParam("id") int id) throws SQLException {
        try {
            vagaDao.remover(id);
            return Response.noContent().build();
        } catch (EntidadeNaoEcontradaException e) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}

