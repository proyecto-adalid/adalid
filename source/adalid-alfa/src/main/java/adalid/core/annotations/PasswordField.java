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

import adalid.core.enums.AutoComplete;
import adalid.core.enums.Kleenean;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * La anotación PasswordField se utiliza para especificar atributos de una propiedad StringProperty o un parámetro StringParameter que contiene y/o
 * captura una contraseña.
 *
 * @author Jorge Campins
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface PasswordField {

    /**
     * autoComplete especifica si los campos de entrada de la propiedad o parámetro deben tener habilitado, o no, el autocompletado. Cuando el usuario
     * comienza a escribir en un campo que tiene habilitado el autocompletado, el navegador debe mostrar y permitir seleccionar alguna de las
     * contraseñas escritas anteriormente. El valor de autoComplete es uno de los elementos de la enumeración AutoComplete. Seleccione ON u OFF para
     * habilitar o inhabilitar el autocompletado, respectivamente. Seleccione NEW_PASSWORD en lugar de ON para que, además de contraseñas escritas
     * anteriormente, el navegador ofrezca a los usuarios contraseñas generadas automáticamente. Alternativamente, omita el atributo o seleccione
     * UNSPECIFIED para utilizar el valor predeterminado. El valor predeterminado es OFF. El valor de este atributo también se puede especificar
     * mediante el método setAutoComplete de la propiedad o parámetro. ADVERTENCIA: el navegador podría ignorar la opción de autocompletado dada por
     * la aplicación.
     *
     * @return autoComplete
     */
    AutoComplete autoComplete() default AutoComplete.UNSPECIFIED; // OFF

    /**
     * feedback especifica si los campos de entrada de la propiedad o parámetro deben mostrar, o no, el grado de fortaleza (débil, aceptable o fuerte)
     * de la contraseña. Su valor es uno de los elementos de la enumeración Kleenean. Seleccione TRUE para mostrar el grado de fortaleza de la
     * contraseña; en caso contrario, seleccione FALSE. Alternativamente, omita el atributo o seleccione UNSPECIFIED para utilizar el valor
     * predeterminado. El valor predeterminado es TRUE si la propiedad o parámetro no utiliza un componente personalizado para la validación y el
     * valor del atributo autoComplete es ON o NEW_PASSWORD; y FALSE en caso contrario. El valor de este atributo también se puede especificar
     * mediante el método setPasswordFeedback de la propiedad o parámetro.
     *
     * @return feedback
     */
    Kleenean feedback() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * ignoreLastPass especifica si los campos de entrada de la propiedad o parámetro deben tener inhabilitado, o no, el autocompletado de LastPass.
     * Su valor es uno de los elementos de la enumeración Kleenean. Seleccione TRUE para inhabilitar el autocompletado de LastPass; en caso contrario,
     * seleccione FALSE. Alternativamente, omita el atributo o seleccione UNSPECIFIED para utilizar el valor predeterminado. El valor predeterminado
     * es TRUE si el valor del atributo autoComplete es OFF o UNSPECIFIED; y FALSE en caso contrario. El valor de este atributo también se puede
     * especificar mediante el método setPasswordIgnoreLastPass de la propiedad o parámetro. ADVERTENCIA: el navegador podría ignorar la opción de
     * autofill dada por la aplicación.
     *
     * @return ignoreLastPass
     */
    Kleenean ignoreLastPass() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * redisplay especifica si los campos de entrada de la propiedad o parámetro deben mostrar, o no, la última contraseña ingresada. Su valor es uno
     * de los elementos de la enumeración Kleenean. Seleccione TRUE para mostrar la última contraseña ingresada; en caso contrario, seleccione FALSE.
     * Alternativamente, omita el atributo o seleccione UNSPECIFIED para utilizar el valor predeterminado. El valor predeterminado es FALSE. El valor
     * de este atributo también se puede especificar mediante el método setPasswordRedisplay de la propiedad o parámetro.
     *
     * @return redisplay
     */
    Kleenean redisplay() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * toggleMask especifica si los campos de entrada de la propiedad o parámetro deben incluir, o no, el icono para mostrar y ocultar la contraseña.
     * Su valor es uno de los elementos de la enumeración Kleenean. Seleccione TRUE para incluir el icono para mostrar y ocultar la contraseña; en
     * caso contrario, seleccione FALSE. Alternativamente, omita el atributo o seleccione UNSPECIFIED para utilizar el valor predeterminado. El valor
     * predeterminado es FALSE. El valor de este atributo también se puede especificar mediante el método setPasswordToggleMask de la propiedad o
     * parámetro.
     *
     * @return toggleMask
     */
    Kleenean toggleMask() default Kleenean.UNSPECIFIED; // FALSE

}
