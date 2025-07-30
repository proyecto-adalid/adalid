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
package adalid.core.annotations;

import adalid.core.enums.*;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * La anotación EntityDocGen se utiliza para controlar la generación de documentación para una entidad.
 *
 * @author Jorge Campins
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface EntityDocGen {

    /**
     * classDiagram indica si se genera, o no, el diagrama de clases de la entidad. Su valor es uno de los elementos de la enumeración Kleenean.
     * Seleccione TRUE para generar el diagrama; en caso contrario, seleccione FALSE. Alternativamente, omita el elemento o seleccione UNSPECIFIED
     * para utilizar el valor predeterminado del atributo. El valor predeterminado del atributo es TRUE.
     *
     * @return classDiagram
     */
    Kleenean classDiagram() default Kleenean.UNSPECIFIED; // TRUE

    /**
     * customMadeClassDiagram indica si el diagrama de clases de la entidad es, o no, un diagrama personalizado (custom-made). Su valor es uno de los
     * elementos de la enumeración Kleenean. Seleccione TRUE si el diagrama es personalizado; en caso contrario, seleccione FALSE. Alternativamente,
     * omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor predeterminado del atributo es FALSE.
     *
     * @return customMadeClassDiagram
     */
    Kleenean customMadeClassDiagram() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * stateDiagram indica si se genera, o no, el diagrama de estados de la entidad. Su valor es uno de los elementos de la enumeración Kleenean.
     * Seleccione TRUE para generar el diagrama; en caso contrario, seleccione FALSE. Alternativamente, omita el elemento o seleccione UNSPECIFIED
     * para utilizar el valor predeterminado del atributo. El valor predeterminado del atributo es TRUE.
     *
     * @return stateDiagram
     */
    Kleenean stateDiagram() default Kleenean.UNSPECIFIED; // TRUE

    /**
     * customMadeStateDiagram indica si el diagrama de estados de la entidad es, o no, un diagrama personalizado (custom-made). Su valor es uno de los
     * elementos de la enumeración Kleenean. Seleccione TRUE si el diagrama es personalizado; en caso contrario, seleccione FALSE. Alternativamente,
     * omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor predeterminado del atributo es FALSE.
     *
     * @return customMadeStateDiagram
     */
    Kleenean customMadeStateDiagram() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * insertActivityDiagram indica si se genera, o no, el diagrama de actividad de la operación insert de la entidad. Su valor es uno de los
     * elementos de la enumeración Kleenean. Seleccione TRUE para generar el diagrama; en caso contrario, seleccione FALSE. Alternativamente, omita el
     * elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor predeterminado del atributo es TRUE.
     *
     * @return insertActivityDiagram
     */
    Kleenean insertActivityDiagram() default Kleenean.UNSPECIFIED; // TRUE

    /**
     * customMadeInsertActivityDiagram indica si el diagrama de actividad de la operación insert de la entidad es, o no, un diagrama personalizado
     * (custom-made). Su valor es uno de los elementos de la enumeración Kleenean. Seleccione TRUE si el diagrama es personalizado; en caso contrario,
     * seleccione FALSE. Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor
     * predeterminado del atributo es FALSE.
     *
     * @return customMadeInsertActivityDiagram
     */
    Kleenean customMadeInsertActivityDiagram() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * updateActivityDiagram indica si se genera, o no, el diagrama de actividad de la operación update de la entidad. Su valor es uno de los
     * elementos de la enumeración Kleenean. Seleccione TRUE para generar el diagrama; en caso contrario, seleccione FALSE. Alternativamente, omita el
     * elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor predeterminado del atributo es TRUE.
     *
     * @return updateActivityDiagram
     */
    Kleenean updateActivityDiagram() default Kleenean.UNSPECIFIED; // TRUE

    /**
     * customMadeUpdateActivityDiagram indica si el diagrama de actividad de la operación update de la entidad es, o no, un diagrama personalizado
     * (custom-made). Su valor es uno de los elementos de la enumeración Kleenean. Seleccione TRUE si el diagrama es personalizado; en caso contrario,
     * seleccione FALSE. Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor
     * predeterminado del atributo es FALSE.
     *
     * @return customMadeUpdateActivityDiagram
     */
    Kleenean customMadeUpdateActivityDiagram() default Kleenean.UNSPECIFIED; // FALSE

}
