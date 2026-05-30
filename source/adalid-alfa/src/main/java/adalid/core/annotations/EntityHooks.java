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
 * La anotación EntityHooks se utiliza para configurar la generación de métodos de intercepción (hooks) en los componentes de la capa de persistencia
 * (Facades) de la entidad. Estos métodos permiten la ejecución de lógica técnica o de preparación mediante interceptores de Jakarta EE antes de las
 * operaciones de base de datos.
 *
 * @author Jorge Campins
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface EntityHooks {

    /**
     * beforePersist indica si se debe generar el método hook 'beforePersist' en el Facade de la entidad. Este método se ejecuta inmediatamente antes
     * de la operación de inserción (persist). Seleccione TRUE para habilitar la generación del hook; en caso contrario, seleccione FALSE. El valor
     * predeterminado es UNSPECIFIED (equivale a FALSE).
     *
     * @return beforePersist
     */
    Kleenean beforePersist() default Kleenean.UNSPECIFIED;

    /**
     * beforeMerge indica si se debe generar el método hook 'beforeMerge' en el Facade de la entidad. Este método se ejecuta inmediatamente antes de
     * la operación de actualización (merge). Seleccione TRUE para habilitar la generación del hook; en caso contrario, seleccione FALSE. El valor
     * predeterminado es UNSPECIFIED (equivale a FALSE).
     *
     * @return beforeMerge
     */
    Kleenean beforeMerge() default Kleenean.UNSPECIFIED;

    /**
     * beforeRemove indica si se debe generar el método hook 'beforeRemove' en el Facade de la entidad. Este método se ejecuta inmediatamente antes de
     * la operación de eliminación (remove). Seleccione TRUE para habilitar la generación del hook; en caso contrario, seleccione FALSE. El valor
     * predeterminado es UNSPECIFIED (equivale a FALSE).
     *
     * @return beforeRemove
     */
    Kleenean beforeRemove() default Kleenean.UNSPECIFIED;

    /**
     * Elemento reservado para las entidades propias de la plataforma
     *
     * @return builtIn
     */
    boolean builtIn() default false;

}
