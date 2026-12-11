package mx.taller.cuentas_api.resource;

import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.service.BeneficiarioService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;

@Component
@Path("/beneficiarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BeneficiarioResource {

    private final BeneficiarioService service;

    public BeneficiarioResource(BeneficiarioService service) {
        this.service = service;
    }

    @GET
    public Response listarTodos() {
        List<Beneficiario> lista = service.listarTodos();
        return Response.ok(lista).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        Beneficiario beneficiario = service.buscarPorId(id);
        return Response.ok(beneficiario).build();
    }

    @POST
    public Response crear(BeneficiarioRequestDto dto, @Context UriInfo uriInfo) {
        Beneficiario creado = service.crear(dto);
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(String.valueOf(creado.getId()))
                .build();
        return Response.created(location).entity(creado).build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, BeneficiarioRequestDto dto) {
        Beneficiario actualizado = service.actualizar(id, dto);
        return Response.ok(actualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        service.eliminar(id);
        return Response.noContent().build();
    }
}