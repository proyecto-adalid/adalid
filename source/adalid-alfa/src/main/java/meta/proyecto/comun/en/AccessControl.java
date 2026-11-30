/*
 * Copyright 2017 Jorge Campins y David Uzcategui
 *
 * Este archivo forma parte de Adalid.
 *
 * Adalid es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos de la
 * licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Adalid se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA; sin
 * siquiera las garantias implicitas de COMERCIALIZACION e IDONEIDAD PARA UN PROPOSITO PARTICULAR.
 *
 * Para mas detalles vea la licencia "GNU General Public License" en http://www.gnu.org/licenses
 */
package meta.proyecto.comun.en;

import adalid.core.*;
import meta.entidad.comun.control.acceso.AccesoAnomalo;
import meta.entidad.comun.control.acceso.AtributoAplicacionAjustable;
import meta.entidad.comun.control.acceso.ClaseFabricador;
import meta.entidad.comun.control.acceso.ColumnasOcultas;
import meta.entidad.comun.control.acceso.ConjuntoSegmento;
import meta.entidad.comun.control.acceso.ElementoSegmento;
import meta.entidad.comun.control.acceso.GrupoUsuario;
import meta.entidad.comun.control.acceso.PaginaEspecial;
import meta.entidad.comun.control.acceso.Rol;
import meta.entidad.comun.control.acceso.RolAplicacion;
import meta.entidad.comun.control.acceso.RolFiltroFuncion;
import meta.entidad.comun.control.acceso.RolFuncion;
import meta.entidad.comun.control.acceso.RolFuncionPar;
import meta.entidad.comun.control.acceso.RolPagina;
import meta.entidad.comun.control.acceso.RolPaginaEspecial;
import meta.entidad.comun.control.acceso.RolUsuario;
import meta.entidad.comun.control.acceso.RolVistaFuncion;
import meta.entidad.comun.control.acceso.Segmento;
import meta.entidad.comun.control.acceso.SeveridadAccesoAnomalo;
import meta.entidad.comun.control.acceso.TipoAccesoAnomalo;
import meta.entidad.comun.control.acceso.TipoRestriccionFormatos;
import meta.entidad.comun.control.acceso.TipoRol;
import meta.entidad.comun.control.acceso.TipoUsuario;
import meta.entidad.comun.control.acceso.Usuario;
import meta.entidad.comun.control.acceso.UsuarioFuncion;
import meta.entidad.comun.control.acceso.UsuarioFuncionPar;
import meta.entidad.comun.control.acceso.UsuarioModulo;
import meta.entidad.comun.control.acceso.UsuarioPasskey;
import meta.entidad.comun.control.acceso.UsuarioPassword;
import meta.entidad.comun.control.acceso.UsuarioSegmento;
import meta.entidad.comun.control.acceso.UsuarioTipoAccesoAnomalo;
import meta.paquete.comun.PaqueteConsultaControlAcceso;
import meta.paquete.comun.PaqueteProcesamientoControlAcceso;
import meta.paquete.comun.PaqueteRegistroControlAcceso;

/**
 * @author Jorge Campins
 */
public class AccessControl extends Project {

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        setImmutableModule(true);
        // <editor-fold defaultstate="collapsed" desc="localization of AccessControl's attributes">
        setLocalizedLabel(ENGLISH, "Access Control");
        setLocalizedLabel(SPANISH, "Control de Acceso");
        /* until 10/11/2026
        setLocalizedShortDescription(ENGLISH, "Access Control Module");
        setLocalizedShortDescription(SPANISH, "Módulo de Control de Acceso");
        /**/
        setLocalizedShortDescription(ENGLISH, """
                                              The Access Control module manages user permissions to execute application functions through a \
                                              role-based access control (RBAC) model, supplemented by personalization, segmentation, supervision \
                                              schemes, field-level permissions, and advanced authentication mechanisms. \
                                              """);
        setLocalizedShortDescription(SPANISH, """
                                              El módulo de Control de Acceso gestiona las autorizaciones de los usuarios para ejecutar las \
                                              funciones del sistema mediante un modelo de control de acceso basado en roles (RBAC), \
                                              complementado con esquemas de personalización, segmentación, supervisión, permisos a nivel de campo \
                                              y mecanismos avanzados de autenticación. \
                                              """);
        /* until 10/11/2026
        setLocalizedDescription(ENGLISH, meta.proyecto.comun.help.en.ControlAcceso.getHelpText());
        setLocalizedDescription(SPANISH, meta.proyecto.comun.help.es.ControlAcceso.getHelpText());
        /**/
        setLocalizedDescription(ENGLISH, ResourceReader.readHtml("meta/proyecto/comun/help/en/ControlAcceso", this));
        setLocalizedDescription(SPANISH, ResourceReader.readHtml("meta/proyecto/comun/help/es/ControlAcceso", this));
        /**/
        // </editor-fold>
    }

    protected AccesoAnomalo AccesoAnomalo;

    protected AtributoAplicacionAjustable AtributoAplicacionAjustable;

    protected ClaseFabricador ClaseFabricador;

//  protected ClienteServicioWeb ClienteServicioWeb;
    protected ColumnasOcultas ColumnasOcultas;

    protected ConjuntoSegmento ConjuntoSegmento;

    protected ElementoSegmento ElementoSegmento;

    protected GrupoUsuario UsuarioX110;

    protected PaginaEspecial PaginaEspecial;

    protected Rol Rol;

    protected RolAplicacion RolAplicacion;

    protected RolFiltroFuncion RolFiltroFuncion;

    protected RolFuncion RolFuncion;

    protected RolFuncionPar RolFuncionPar;

    protected RolPagina RolPagina;

    protected RolPaginaEspecial RolPaginaEspecial;

    protected RolUsuario RolUsuario;

    protected RolVistaFuncion RolVistaFuncion;

    protected Segmento Segmento;

    protected SeveridadAccesoAnomalo SeveridadAccesoAnomalo;

    protected TipoAccesoAnomalo TipoAccesoAnomalo;

    protected TipoRestriccionFormatos TipoRestriccionFormatos;

    protected TipoRol TipoRol;

    protected TipoUsuario TipoUsuario;

    protected Usuario Usuario;

    protected UsuarioFuncion UsuarioFuncion;

    protected UsuarioFuncionPar UsuarioFuncionPar;

    protected UsuarioModulo UsuarioModulo;

    protected UsuarioPasskey UsuarioX120;

    protected UsuarioPassword UsuarioPassword;

    protected UsuarioSegmento UsuarioSegmento;

    protected UsuarioTipoAccesoAnomalo UsuarioTipoAccesoAnomalo;

    protected PaqueteConsultaControlAcceso consulta;

    protected PaqueteProcesamientoControlAcceso procesamiento;

    protected PaqueteRegistroControlAcceso registro;

}
