/*
 * Copyright 2017-2026 Jorge Campins y David Uzcategui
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
package adalid.core.routines;

import adalid.commons.util.*;
import adalid.core.interfaces.*;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class UserRoutineVariable {

    UserRoutineVariable(UserRoutine routine, Class<? extends Entity> entityClass, String name) {
        _routine = routine;
        _entityClass = entityClass;
        _name = name;
        _id = 0 - LongUtils.getNewId();
    }

    private final UserRoutine _routine;

    public UserRoutine getRoutine() {
        return _routine;
    }

    private final Class<? extends Entity> _entityClass;

    public Class<? extends Entity> getEntityClass() {
        return _entityClass;
    }

    private Entity _entity;

    public Entity getEntity() {
        return _entity;
    }

    void setEntity(Entity entity) {
        _entity = entity;
    }

    private final String _name;

    public String getName() {
        return _name;
    }

    private final Long _id;

    public Long getId() {
        return _id;
    }

    private String _description;

    public String getDescription() {
        return _description == null || _descriptionName != null ? _description : StringEscapeUtils.escapeHtml(_description);
    }

    /**
     * El método setDescription se utiliza para establecer la descripción de la variable de rutina mediante una cadena de texto o fragmento HTML en
     * línea.
     * <p>
     * Para descripciones extensas, estructuradas con listas o formateadas con estilos enriquecidos, se recomienda utilizar un archivo HTML externo
     * mediante {@link #setDescriptionName(String)}.
     *
     * @param description descripción de la variable
     * @return esta instancia de variable de rutina (fluent)
     */
    public UserRoutineVariable setDescription(String description) {
        _description = StringUtils.trimToNull(description);
        return this;
    }

    private String _descriptionName;

    public String getDescriptionName() {
        return _descriptionName;
    }

    /**
     * El método setDescriptionName se utiliza para establecer el nombre del recurso externo (archivo HTML) que contiene la descripción enriquecida de
     * la variable de rutina.
     * <p>
     * El archivo HTML debe ubicarse en el subdirectorio {@code html/meta/rutina/{nombre_clase_rutina}} dentro de {@code src/main/resources}, donde
     * {@code {nombre_clase_rutina}} corresponde al nombre simple de la clase Java de la rutina a la que pertenece esta variable.
     * <p>
     * La extensión {@code .html} se infiere automáticamente si se omite.
     *
     * @param descriptionName nombre del archivo o recurso HTML de descripción de la variable (con o sin extensión .html)
     * @return esta instancia de variable de rutina (fluent)
     */
    public UserRoutineVariable setDescriptionName(String descriptionName) {
        _descriptionName = StringUtils.trimToNull(descriptionName);
        return this;
    }

}
