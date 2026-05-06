package pe.edu.galaxy.training.api.mtc.rest.jersey;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.EntidadBusquedaDto;
import pe.edu.galaxy.training.api.mtc.rest.dto.response.PageMemDto;
import pe.edu.galaxy.training.api.mtc.rest.service.BusquedaService;

import java.util.List;

@Slf4j
@Component
@Path("/centros-evaluacion")
@Produces(MediaType.APPLICATION_JSON)
public class CentroEvaluacionJerseyRest {

    @Autowired
    private BusquedaService busquedaService;

    @GET
    public Response buscar(
            @QueryParam("depCod")  String depCod,
            @QueryParam("provCod") String provCod,
            @QueryParam("distCod") String distCod,
            @QueryParam("page") @DefaultValue("0")  int page,
            @QueryParam("size") @DefaultValue("10") int size) {

        log.info("Jersey GET /centros-evaluacion depCod={} provCod={} distCod={} page={} size={}",
                depCod, provCod, distCod, page, size);

        List<EntidadBusquedaDto> todos = busquedaService.buscarCentrosEvaluacion(depCod, provCod, distCod);
        PageMemDto<EntidadBusquedaDto> paginado = new PageMemDto<>(todos, page, size);
        return Response.ok(paginado).build();
    }
}
