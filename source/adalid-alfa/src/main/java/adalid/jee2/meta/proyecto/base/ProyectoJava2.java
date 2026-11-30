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
package adalid.jee2.meta.proyecto.base;

import adalid.commons.bundles.Bundle;
import adalid.commons.util.*;
import adalid.core.*;
import adalid.core.enums.Navigability;
import adalid.core.interfaces.*;
import adalid.core.jee.JavaWebModule;
import adalid.jee2.SpecialPage;
import java.awt.Component;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import meta.psm.EntityAttributeKeys;
import meta.psm.PageAttributeKeys;
import meta.psm.ProjectAttributeKeys;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
public abstract class ProyectoJava2 extends ProyectoJava1 {

    private static final Logger logger = LogManager.getLogger(Project.class);

    public ProyectoJava2() {
        super();
    }

    // <editor-fold defaultstate="collapsed" desc="static final arrays">
    private static final String[] NECESSARY_BPL_ENTITY_NAMES = {
        "Usuario"
    };

    private static final String[] NECESSARY_DAO_ENTITY_NAMES = {
        "AccesoAnomalo",
        "AtributoAplicacionAjustable",
        "AccionArchivoCargado",
        "ArchivoAdjunto",
        "ClaseRecurso",
        // "ClienteServicioWeb",
        "ColumnasOcultas",
        "ConjuntoSegmento",
        "DialogoDinamicoRemoto",
        "Dominio",
        "DominioParametro",
        "ElementoSegmento",
        "FiltroFuncion",
        "Funcion",
        "FuncionParametro",
        "GrupoUsuario",
        "ModuloAplicacion",
        "Pagina",
        "PaginaEspecial",
        "Parametro",
        "RastroFuncion",
        "RastroInforme",
        "RastroProceso",
        "RastroProcesoNativo",
        "Rol",
        "RolAplicacion",
        "RolFiltroFuncion",
        "RolFuncion",
        "RolFuncionPar",
        "RolPagina",
        "RolPaginaEspecial",
        "RolUsuario",
        "RolVistaFuncion",
        "SeveridadAccesoAnomalo",
        "TareaUsuario",
        "TareaUsuarioCorreo",
        "TipoAccesoAnomalo",
        "Usuario",
        "UsuarioModulo",
        "UsuarioPasskey",
        "UsuarioPassword",
        "UsuarioSegmento",
        "UsuarioTipoAccesoAnomalo",
        "VistaFuncion"
    };

    // Found 54 matches of import (\w+\.)+\w+Facade\w+; in 17 files.
    // Among them are the following 20 non-enumeration entities.
    private static final String[] NECESSARY_DAF_ENTITY_NAMES = {
        "AccesoAnomalo",
        "ArchivoAdjunto",
        "ClaseRecurso",
        // "ClienteServicioWeb",
        "ColumnasOcultas",
        "ConjuntoSegmento",
        "DialogoDinamicoRemoto",
        "Dominio",
        "FiltroFuncion",
        "Funcion",
        "FuncionParametro",
        "GrupoUsuario",
        "Pagina",
        "PaginaEspecial",
        "Parametro",
        "RastroFuncion",
        "RastroInforme",
        "RastroProceso",
        "RastroProcesoNativo",
        "Rol",
        "RolAplicacion",
        "TareaUsuario",
        "TareaUsuarioCorreo",
        "TipoAccesoAnomalo",
        "Usuario",
        "UsuarioPasskey",
        "UsuarioTipoAccesoAnomalo",
        "VistaFuncion"
    };

    private static final String[] NECESSARY_IMPORT_ENTITY_NAMES = {
        "ArchivoImportado",
        "CodigoCaracteres",
        "FormatoArchivoImportado",
        "LineaArchivoImportado",
        "TipoArchivoImportado"
    };

    private static final String[] NECESSARY_JASPER_ENTITY_NAMES = {
        "ClaseInformeJasper",
        "DatoInformeJasper",
        "ExpresionInformeJasper"
    };

    private static final String[] X_PAGE_ARCHETYPE_NAMES = {
        "ArchivoAdjunto",
        "ElementoSegmento",
        "FuncionParametro",
        "RastroFuncion",
        "RastroFuncionPar",
        "RastroInforme",
        "RastroProceso",
        "TareaUsuario",
        "Usuario",
        "VistaFuncionCol"
    };

    private static final String[] X_PAGE_NAMES = {
        "EjecucionRutinaUsuario11",
        "Usuario34",
        "VistaFuncionCol21PorVista"
    };

    private static final String[] STRICTLY_PERSONALIZED_READING_PAGE_NAMES = {
        // "UsuarioPasskey21",
        "FiltroFuncion21PorFuncion",
        "VistaFuncion21PorFuncion"
    };

    private static final String[] SPECIAL_PAGE_NAMES = {
        "Favoritos",
        "Menu",
        "Personalizacion",
        "HypertextFileViewer",
        "MultimediaPlayer",
        "StreamedContentViewer",
        "TextFileViewer"
    };

    private static final String[] SPECIAL_PAGE_ENTITY_NAMES = {
        "PaginaUsuario"
    };

    private static final String[] SPECIAL_HELP_PAGE_NAMES = {
        "Favoritos",
        "Menu",
        "Personalizacion"
    };

    private static final String[] SPECIAL_HELP_COMPONENT_NAMES = {
        "barraBotonesAccion1",
        "barraBotonesAccion2",
        "dialogoFiltrarConsulta",
        "dialogoGuardarConsulta"
    };
    // </editor-fold>

    @Override
    public boolean analyze() {
        boolean analyzed = super.analyze();
        analyzed &= checkRequiredArtifacts();
        return analyzed;
    }

    private boolean checkRequiredArtifacts() {
        boolean ok = true;
        Set<String> entities = getEntitiesMap().keySet();
        Set<String> importSet = new TreeSet<>();
        importSet.addAll(getCsvImportSet());
        importSet.addAll(getJsonImportSet());
        importSet.addAll(getZipImportSet());
        if (!importSet.isEmpty()) {
            logger.info("these entities have enabled code generation for importing CSV, JSON or ZIP files: " + importSet);
            Set<String> missingEntities = new TreeSet<>(Arrays.asList(NECESSARY_IMPORT_ENTITY_NAMES));
            missingEntities.removeAll(entities);
            if (!missingEntities.isEmpty()) {
                ok = false;
                logger.error("these entities must be added to the project: " + missingEntities);
            }
            Class<? extends Entity> c = getImportedFileTypeEntityClass();
            if (c != null) {
                Entity e = getEntity(c);
                if (e != null) {
                    Set<String> instances = e.getInstancesMap().keySet();
                    Set<String> snakes = importSet.stream().map(StrUtils::getUpperSnakeCase).collect(Collectors.toSet());
                    Set<String> missingInstances = new TreeSet<>(snakes);
                    missingInstances.removeAll(instances);
                    if (!missingInstances.isEmpty()) {
                        ok = false;
                        if (instances.isEmpty()) {
                            logger.warn(c + " contains no instances");
                        } else {
                            logger.info(c + " contains these instances: " + instances);
                        }
//                      logger.warn("these instances are required to generate CSV file import code: " + snakes);
                        logger.error("these instances must be added to " + c.getSimpleName() + ": " + missingInstances);
                    }
                }
            }
        }
        Set<String> configSet = getJasperExpressionEditorSet();
        if (!configSet.isEmpty()) {
            logger.info("these entities have enabled code generation for advanced JasperReports configuration: " + configSet);
            Set<String> missingEntities = new TreeSet<>(Arrays.asList(NECESSARY_JASPER_ENTITY_NAMES));
            missingEntities.removeAll(entities);
            if (!missingEntities.isEmpty()) {
                ok = false;
                logger.error("these entities must be added to the project: " + missingEntities);
            }
        }
        return ok;
    }

    public List<String> getSpecialHelpPageNamesList() {
        return Arrays.asList(SPECIAL_HELP_PAGE_NAMES);
    }

    public List<String> getSpecialHelpComponentNamesList() {
        return Arrays.asList(SPECIAL_HELP_COMPONENT_NAMES);
    }

    @Override
    public void addDirectives() {
        super.addDirectives();
//      addFileExclusionPattern("^.*/sun-ejb-jar\\.xml$"); // excluir los archivos sun-ejb-jar.xml
        /* commented since 20200216
        Map<String, ? extends Display> displays = getDisplaysMap();
        for (String name : X_PAGE_NAMES) {
            if (!displays.containsKey(name)) {
                addFileExclusionPattern("^.*" + "/pages/impl/" + name + "\\.java$");
            }
        }
        /**/
    }

    @Override
    public void addAttributes() {
        super.addAttributes();
        /**/
        addAttribute(ProjectAttributeKeys.CUSTOM_LAYOUT, false);
        addAttribute(ProjectAttributeKeys.HLB_RENDERING, false);
        addAttribute(ProjectAttributeKeys.HCB_RENDERING, false);
        addAttribute(ProjectAttributeKeys.HRB_RENDERING, false);
        addAttribute(ProjectAttributeKeys.INLINE_HELP_RENDERING, true);
        addAttribute(ProjectAttributeKeys.PARTIAL_STATE_SAVING, true);
//      addAttribute(ProjectAttributeKeys.SESSION_TIMEOUT, 30);
        /**/
        addAttribute("primefaces_collection_string_escape", false);
        addAttribute("primefaces_column_header_escape", false);
        addAttribute("primefaces_confirm_escape", false);
        addAttribute("primefaces_embedded_document_escape", false);
        addAttribute("primefaces_inline_help_escape", false);
        addAttribute("primefaces_messages_escape", false);
        addAttribute("primefaces_mind_map_escape", false);
        addAttribute("primefaces_output_label_escape", false);
        addAttribute("primefaces_output_text_escape", false);
        addAttribute("primefaces_rich_text_escape", false);
//      addAttribute("primefaces_tooltip_escape", false);
        /**/
        Entity entity;
        Map<String, Entity> entitiesMap = getEntitiesMap();
        for (String name : X_PAGE_ARCHETYPE_NAMES) {
            if (entitiesMap.containsKey(name)) {
                entity = entitiesMap.get(name);
//              entity.addAttribute(EntityAttributeKeys.PAGE_ARCHETYPE_CLASS_NAME_SUFFIX, "X");
                entity.addAttribute(EntityAttributeKeys.PAGE_ARCHETYPE_PACKAGE_NAME_SUFFIX, "ext");
            }
        }
        /**/
        for (String name : X_PAGE_NAMES) {
            addAttribute(Page.class, name,
                KVP.join(PageAttributeKeys.ABSTRACT, true)
            );
        }
        /**/
        for (String name : STRICTLY_PERSONALIZED_READING_PAGE_NAMES) {
            addAttribute(Page.class, name,
                KVP.join(PageAttributeKeys.STRICTLY_PERSONALIZED_READING, true)
            );
        }
        /**/
        final String directory = "special-page/"; // /language/ and /country/ are replaced by Locale getLanguage() and getCountry()
        final String extension = "." + getWebPageFileExtension();
        for (String name : SPECIAL_PAGE_NAMES) {
            addAttribute(Page.class, name,
                KVP.join(PageAttributeKeys.HELP_FILE_NAME, directory + name + extension)
            );
        }
        /**/
        for (String name : SPECIAL_PAGE_ENTITY_NAMES) {
            if (entitiesMap.containsKey(name)) {
                entity = entitiesMap.get(name);
                entity.setDisplayAvailable(true); // true to generate the corresponding archetype
            }
        }
        /**/
        addHelpPageTextAttributes();
    }

    public void addHolidaysListBeanAttribute() {
        final String beanName = "holidaysList";
        addHolidaysListBeanAttribute(beanName);
    }

    public void addHolidaysListBeanAttribute(String beanName) {
        final String classSimpleName = "HolidaysList";
        addBeanAttribute(classSimpleName, beanName);
    }

    /*
    public String getAtNullIsInvalid() {
        return EmailConstants.AT_NULL_IS_INVALID;
    }

    /**/
    /**
     * @param name attribute name
     * @return the help document
     */
    public String getHelpDocumentAttribute(String name) {
        Object attribute = getKeyValuePairAttribute(name, PageAttributeKeys.HELP_EMBEDDED_DOCUMENT);
        return attribute == null ? getHelpDocument() : attribute.toString();
    }

    /**
     * @param name attribute name
     * @return the help file name
     */
    public String getHelpFileNameAttribute(String name) {
        Object attribute = getKeyValuePairAttribute(name, PageAttributeKeys.HELP_FILE_NAME);
        return attribute == null ? getHelpFileName() : attribute.toString();
    }

    /**
     * @param name attribute name
     * @return the help text
     */
    public String getHelpPageTextAttribute(String name) {
        Object attribute = getKeyValuePairAttribute(name, PageAttributeKeys.HELP_PAGE_TEXT);
        return attribute == null ? null : attribute.toString();
    }

    /**
     * add text to special help pages
     */
    private void addHelpPageTextAttributes() {
        String pid, str;
        pid = "Favoritos";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.Favoritos(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/Favoritos", this);
        /**/
        addAttribute(Page.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.Favoritos(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/Favoritos", this);
        /**/
        addAttribute(Page.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        pid = "Menu";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.Menu(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/Menu", this);
        /**/
        addAttribute(Page.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.Menu(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/Menu", this);
        /**/
        addAttribute(Page.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        pid = "Personalizacion";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.Personalizacion(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/Personalizacion", this);
        /**/
        addAttribute(Page.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.Personalizacion(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/Personalizacion", this);
        /**/
        addAttribute(Page.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        pid = "barraBotonesAccion1";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.BarraBotonesAccion1(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/BarraBotonesAccion1", this);
        /**/
        addAttribute(Component.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.BarraBotonesAccion1(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/BarraBotonesAccion1", this);
        /**/
        addAttribute(Component.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        pid = "barraBotonesAccion2";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.BarraBotonesAccion2(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/BarraBotonesAccion2", this);
        /**/
        addAttribute(Component.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.BarraBotonesAccion2(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/BarraBotonesAccion2", this);
        /**/
        addAttribute(Component.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        pid = "dialogoFiltrarConsulta";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.DialogoFiltrarConsulta(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/DialogoFiltrarConsulta", this);
        /**/
        addAttribute(Component.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.DialogoFiltrarConsulta(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/DialogoFiltrarConsulta", this);
        /**/
        addAttribute(Component.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        pid = "dialogoGuardarConsulta";
        /* until 10/11/2026
        str = (new adalid.jee2.help.en.DialogoGuardarConsulta(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/en/DialogoGuardarConsulta", this);
        /**/
        addAttribute(Component.class, pid + ":en",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
        /* until 10/11/2026
        str = (new adalid.jee2.help.es.DialogoGuardarConsulta(this)).getHelpPageText();
        /**/
        str = ResourceReader.readHtml("adalid/jee2/help/es/DialogoGuardarConsulta", this);
        /**/
        addAttribute(Component.class, pid + ":es",
            KVP.join(PageAttributeKeys.HELP_PAGE_TEXT, str)
        );
    }

    @Override
    public void configureGenerator() {
        super.configureGenerator();
        addSpecialPageCalendarioProcesos();
        addSpecialPageDistribucionTareas();
        addSpecialPageIndicadoresGestion();
        addSpecialPageMapa();
        addSpecialPageMapaGoogle();
    }

    protected final SpecialPage paginaCalendarioProcesos = SpecialPage.of("CalendarioProcesos", "/faces/views/base/code/CalendarioProcesos.xhtml");

    private void addSpecialPageCalendarioProcesos() {
        paginaCalendarioProcesos.setIconClass("fa fa-calendar-check-o");
        paginaCalendarioProcesos.setLocalizedLabel(Bundle.ENGLISH, "Scheduled processes");
        paginaCalendarioProcesos.setLocalizedLabel(Bundle.SPANISH, "Procesos calendarizados");
        paginaCalendarioProcesos.setLocalizedShortDescription(Bundle.ENGLISH, "Execution of scheduled processes");
        paginaCalendarioProcesos.setLocalizedShortDescription(Bundle.SPANISH, "Ejecución de procesos calendarizados");
        paginaCalendarioProcesos.setStartOption(false);
        addSpecialPage(paginaCalendarioProcesos);
    }

    protected final SpecialPage paginaDistribucionTareas = SpecialPage.of("DistribucionTareas", "/faces/views/base/code/DistribucionTareas.xhtml");

    private void addSpecialPageDistribucionTareas() {
        paginaDistribucionTareas.setIconClass("fa fa-bar-chart");
        paginaDistribucionTareas.setLocalizedLabel(Bundle.ENGLISH, "Task distribution");
        paginaDistribucionTareas.setLocalizedLabel(Bundle.SPANISH, "Distribución de tareas");
        paginaDistribucionTareas.setLocalizedShortDescription(Bundle.ENGLISH, "Task distribution charts");
        paginaDistribucionTareas.setLocalizedShortDescription(Bundle.SPANISH, "Gráficos de distribución de tareas");
        paginaDistribucionTareas.setPublicView(true);
        paginaDistribucionTareas.setStartOption(false);
        addSpecialPage(paginaDistribucionTareas);
    }

    protected final SpecialPage paginaIndicadoresGestion = SpecialPage.of("IndicadoresGestion", "/faces/views/base/code/IndicadoresGestion.xhtml");

    private void addSpecialPageIndicadoresGestion() {
        paginaIndicadoresGestion.setIconClass("fa fa-dashboard");
        paginaIndicadoresGestion.setLocalizedLabel(Bundle.ENGLISH, "Dashboard");
        paginaIndicadoresGestion.setLocalizedLabel(Bundle.SPANISH, "Tablero");
        paginaIndicadoresGestion.setLocalizedShortDescription(Bundle.ENGLISH, "Task Management Dashboard");
        paginaIndicadoresGestion.setLocalizedShortDescription(Bundle.SPANISH, "Tablero de Gestión de Tareas");
        paginaIndicadoresGestion.setPublicView(true);
        paginaIndicadoresGestion.setStartOption(true);
        addSpecialPage(paginaIndicadoresGestion);
    }

    protected final SpecialPage paginaMapa = SpecialPage.of("Mapa", "/faces/views/base/code/Mapa.xhtml");

    private void addSpecialPageMapa() {
        paginaMapa.setIconClass("fa fa-sitemap fa-rotate-270");
        paginaMapa.setLocalizedLabel(Bundle.ENGLISH, "Site Map");
        paginaMapa.setLocalizedLabel(Bundle.SPANISH, "Mapa del Sitio");
        paginaMapa.setLocalizedShortDescription(Bundle.ENGLISH, "Site Map");
        paginaMapa.setLocalizedShortDescription(Bundle.SPANISH, "Mapa del Sitio");
        paginaMapa.setPublicView(true);
        paginaMapa.setStartOption(true);
        addSpecialPage(paginaMapa);
    }

    protected final SpecialPage paginaMapaGoogle = SpecialPage.of("MapaGoogle", "/faces/views/base/code/MapaGoogle.xhtml");

    private void addSpecialPageMapaGoogle() {
        paginaMapaGoogle.setIconClass("fa fa-map-marker");
        paginaMapaGoogle.setLocalizedLabel(Bundle.ENGLISH, "Google Map");
        paginaMapaGoogle.setLocalizedLabel(Bundle.SPANISH, "Mapa Google");
        paginaMapaGoogle.setLocalizedShortDescription(Bundle.ENGLISH, "Google Map");
        paginaMapaGoogle.setLocalizedShortDescription(Bundle.SPANISH, "Mapa Google");
        paginaMapaGoogle.setPublicView(true);
        paginaMapaGoogle.setStartOption(false);
        addSpecialPage(paginaMapaGoogle);
    }

    @Override
    protected void disablePrivateAndOtherContextEntitiesCodeGen() {
        addEntitiesReferencedByPageFields(true);
        addEntitiesReferencedByLocalEntities();
        super.disablePrivateAndOtherContextEntitiesCodeGen();
    }

    private final Set<String> _entitiesReferencedByLocalPageFields = new TreeSet<>();

    private final Set<String> _entitiesReferencedByLocalPageEntities = new TreeSet<>();

    private final Set<String> _contextsReferencedByLocalPageEntities = new TreeSet<>();

    protected void addEntitiesReferencedByPageFields(boolean hidden) {
        Set<Entity> entities;
        for (Project module : getModulesList()) {
            if (module instanceof JavaWebModule jwm) {
                for (Page page : jwm.getPagesList()) {
                    if (page.isApplicationDefaultLocation()) {
                        entities = page.getEntitiesReferencedByFields(hidden);
                        if (entities != null && !entities.isEmpty()) {
                            for (Entity entity : entities) {
                                /* until 22/08/2024
                                if (entity == null || entity instanceof EnumerationEntity) {
                                    continue;
                                }
                                /**/
                                _entitiesReferencedByLocalPageFields.add(entity.getDataClass().getSimpleName());
                            }
                        }
                        addLocalPageEntity(page.getEntity());
                        addLocalPageEntity(page.getMaster());
                    }
                }
            }
        }
        int size = _contextsReferencedByLocalPageEntities.size();
        String s = size == 1 ? "another app is" : size > 1 ? size + " other apps are" : null;
        if (s != null) {
            logger.info(s + " being referenced by local entities " + _contextsReferencedByLocalPageEntities);
        }
    }

    private void addLocalPageEntity(Entity entity) {
        if (entity == null) {
            return;
        }
        String entityName = entity.getDataClass().getSimpleName();
        if (_entitiesReferencedByLocalPageEntities.contains(entityName)) {
            return;
        }
        _entitiesReferencedByLocalPageEntities.add(entityName);
        Entity entityRoot = entity.getRoot();
        for (Property property : entityRoot.getPropertiesList()) {
            if (property instanceof Entity reference) {
                addLocalPageEntityReference(reference);
            }
        }
        for (Operation operation : entityRoot.getOperationsList()) {
            for (Parameter parameter : operation.getParametersList()) {
                if (parameter instanceof Entity reference) {
                    addLocalPageEntityReference(reference);
                }
            }
        }
    }

    private void addLocalPageEntityReference(Entity reference) {
        _entitiesReferencedByLocalPageEntities.add(reference.getDataClass().getSimpleName());
        Entity referenceRoot = reference.getRoot();
        if (referenceRoot.isApplicationDefaultLocation()) {
            return;
        }
        String host = StringUtils.trimToEmpty(referenceRoot.getApplicationOrigin());
        String root = StringUtils.trimToEmpty(referenceRoot.getApplicationContextRoot());
        _contextsReferencedByLocalPageEntities.add(host + "/" + root);
    }

    private final Set<String> _entitiesReferencedByLocalEntities = new TreeSet<>();

    protected void addEntitiesReferencedByLocalEntities() {
        for (Entity entity : getEntitiesList()) {
            if (entity.isApplicationDefaultLocation()) {
                addReferencedEntity(entity);
            }
        }
        if (isMultiApplication()) {
            int size = _entitiesReferencedByLocalEntities.size();
            if (size > 0) {
                logger.info(size + " entities being referenced by local entities "/* + _entitiesReferencedByLocalEntities*/);
            }
        }
    }

    private void addReferencedEntity(Entity entity) {
        String entityName = entity.getDataClass().getSimpleName();
        if (_entitiesReferencedByLocalEntities.contains(entityName)) {
            return;
        }
        _entitiesReferencedByLocalEntities.add(entityName);
        Entity entityRoot = entity.getRoot();
        for (Property property : entityRoot.getPropertiesList()) {
            if (property instanceof Entity reference) {
                addReferencedEntity(reference);
            }
        }
        for (EntityCollection collection : entityRoot.getEntityCollectionsList()) {
            addReferencedEntity(collection.getTargetEntity());
        }
        List<Property> referencesList = entityRoot.getReferencesList();
        for (Property reference : referencesList) {
            if (reference instanceof EntityReference entityReference) {
                if (Navigability.BIDIRECTIONAL.equals(entityReference.getNavigability())) {
                    addReferencedEntity(entityReference.getDeclaringEntityRoot());
                }
            }
        }
        for (Operation operation : entityRoot.getOperationsList()) {
            for (Parameter parameter : operation.getParametersList()) {
                if (parameter instanceof Entity reference) {
                    addReferencedEntity(reference);
                }
            }
        }
        for (Class<?> subclass : entityRoot.getSubclassesList()) {
            Entity subentity = getEntity(subclass);
            if (subentity != null) {
                addReferencedEntity(subentity);
            }
        }
    }

    @Override
    protected boolean isOptionalBplCodeGen(Entity entity) {
        return !(entity == null || necessary(entity, NECESSARY_BPL_ENTITY_NAMES));
    }

    @Override
    protected boolean isOptionalDaoCodeGen(Entity entity) {
        return !(entity == null || necessaryDao(entity) || necessary(entity, NECESSARY_DAO_ENTITY_NAMES));
    }

    private boolean necessaryDao(Entity entity) {
        // Each entity requires Entity Class, Constants and Entity Base Interface
        // Each enumeration entity also requires Enumeration
        return _entitiesReferencedByLocalEntities.contains(entity.getDataClass().getSimpleName());
    }

    @Override
    protected boolean isOptionalDafCodeGen(Entity entity) {
        /* until 22/08/2024
        return !(entity == null || entity instanceof EnumerationEntity || necessaryDaf(entity) || necessary(entity, NECESSARY_DAF_ENTITY_NAMES));
        /**/
        return (entity instanceof EnumerationEntity) ? isOptionalDaoCodeGen(entity)
            : !(entity == null || necessaryDaf(entity) || necessary(entity, NECESSARY_DAF_ENTITY_NAMES));
    }

    private boolean necessaryDaf(Entity entity) {
        // Each entity reference page field requires conversion and each Converter requires the Facade
        return _entitiesReferencedByLocalPageFields.contains(entity.getDataClass().getSimpleName());
    }

    private boolean necessary(Entity entity, String[] simpleNames) {
        return ArrayUtils.contains(simpleNames, entity.getDataClass().getSimpleName());
    }

}
