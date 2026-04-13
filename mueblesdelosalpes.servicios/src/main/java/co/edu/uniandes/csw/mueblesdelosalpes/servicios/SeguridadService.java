/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Usuario;
import co.edu.uniandes.csw.mueblesdelosalpes.excepciones.AutenticacionException;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioSeguridadMockLocal;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/Seguridad")
@Stateless
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SeguridadService {

    /**
     * Referencia al Ejb de seguridad encargado de realizar la autenticación.
     */
    @EJB
    private IServicioSeguridadMockLocal seguridadEjb;

    /**
     * Servicio POST para ingresar/autenticar en el sistema.
     * @param usuario El usuario con sus credenciales.
     * @return Usuario autenticado o lanza excepción si es inválido.
     */
    @POST
    @Path("login/")
    public Usuario login(Usuario usuario) throws AutenticacionException {
        return seguridadEjb.ingresar(usuario.getLogin(), usuario.getContraseña());
    }

    /**
     * Servicio GET requerido para cumplir con el enunciado, retorna la información 
     * a partir del nombre de usuario. Al no estar implementado en el EJB, es un método dummy.
     * @param login del usuario
     * @return Response vacía o mensaje informativo.
     */
    @GET
    @Path("info/{login}")
    public Response getInfo(@PathParam("login") String login) {
        // Como el EJB ServicioSeguridadMock solo tiene ingresar, 
        // este método está de demostración para el verbo GET.
        return Response.status(Response.Status.OK).entity("Método GET no soportado por el EJB actual para: " + login).build();
    }

    /**
     * Servicio PUT requerido para cumplir con el enunciado, para actualizar estado de sesión.
     * @param login del usuario a modificar sesión
     * @param usuario información extra para actualización
     */
    @PUT
    @Path("update/{login}")
    public Response updateSession(@PathParam("login") String login, Usuario usuario) {
        // Demostración del verbo PUT
        return Response.status(Response.Status.OK).entity("Atributos de sesión/seguridad actualizados (Dummy)").build();
    }

    /**
     * Servicio DELETE requerido para desconectar/eliminar la sesión del usuario.
     * @param login del usuario
     */
    @DELETE
    @Path("logout/{login}")
    public Response logout(@PathParam("login") String login) {
        // Demostración del verbo DELETE
        return Response.status(Response.Status.OK).entity("Sesión finalizada (Dummy) para " + login).build();
    }

}
