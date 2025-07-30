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
 * La anotación TimestampField se utiliza para establecer atributos de propiedades y parámetros Timestamp.
 *
 * @author Jorge Campins
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface TimestampField {

    /**
     * precision específica la precisión o cantidad de decimales (en los segundos) de la propiedad o parámetro. Su valor debe ser un número entero
     * entre 0 y 6. El valor predeterminado dependerá de cada plataforma.
     *
     * @return precision
     */
    int precision() default -1; // Constants.DEFAULT_TIME_PRECISION;

    /**
     * disabledDays indica si el valor de la propiedad o parámetro puede ser, o no, cualquier día de la semana que no sea excluído por otro elemento
     * de esta anotación. Su valor es uno de los elementos de la enumeración Kleenean. Seleccione FALSE si el valor de la propiedad o parámetro puede
     * ser cualquier día de la semana; en caso contrario, seleccione TRUE. Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar
     * el valor predeterminado del atributo. El valor predeterminado del atributo es FALSE.
     *
     * @return disabledDays
     */
    Kleenean disabledDays() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * disabledDates indica si el valor de la propiedad o parámetro puede ser, o no, cualquier fecha que no sea excluída por otro elemento de esta
     * anotación. Su valor es uno de los elementos de la enumeración Kleenean. Seleccione FALSE si el valor de la propiedad o parámetro puede ser
     * cualquier fecha; en caso contrario, seleccione TRUE. Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar el valor
     * predeterminado del atributo. El valor predeterminado del atributo es FALSE.
     *
     * @return disabledDates
     */
    Kleenean disabledDates() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * disabledWeekends indica si el valor de la propiedad o parámetro puede ser, o no, un día de fin de semana (Sábado o Domingo). Su valor es uno de
     * los elementos de la enumeración Kleenean. Seleccione FALSE si el valor de la propiedad o parámetro puede ser un día de fin de semana; en caso
     * contrario, seleccione TRUE. Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El
     * valor predeterminado del atributo es FALSE.
     *
     * @return disabledWeekends
     */
    Kleenean disabledWeekends() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * disabledWeekdays indica si el valor de la propiedad o parámetro puede ser, o no, un día de semana (Lunes a Viernes). Su valor es uno de los
     * elementos de la enumeración Kleenean. Seleccione FALSE si el valor de la propiedad o parámetro puede ser un día de semana; en caso contrario,
     * seleccione TRUE. Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor
     * predeterminado del atributo es FALSE.
     *
     * @return disabledWeekdays
     */
    Kleenean disabledWeekdays() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * disabledHolidays indica si el valor de la propiedad o parámetro puede ser, o no, un día feriado. Su valor es uno de los elementos de la
     * enumeración Kleenean. Seleccione FALSE si el valor de la propiedad o parámetro puede ser un día feriado; en caso contrario, seleccione TRUE.
     * Alternativamente, omita el elemento o seleccione UNSPECIFIED para utilizar el valor predeterminado del atributo. El valor predeterminado del
     * atributo es FALSE.
     *
     * @return disabledHolidays
     */
    Kleenean disabledHolidays() default Kleenean.UNSPECIFIED; // FALSE

    /**
     * yearRange específica el intervalo predeterminado del año para esta propiedad o parámetro. Su valor debe ser un número entero entre 5 y 100. El
     * valor predeterminado es 5.
     *
     * @return yearRange
     */
    int yearRange() default -1; // Constants.DEFAULT_YEAR_RANGE;

    /**
     * minHour específica el menor valor que puede tomar la hora en esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y 23. El
     * valor predeterminado es 0.
     *
     * @return minHour
     */
    int minHour() default -1; // 0;

    /**
     * maxHour específica el mayor valor que puede tomar la hora en esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y 23. El
     * valor predeterminado es 23.
     *
     * @return maxHour
     */
    int maxHour() default -1; // 23;

    /**
     * stepHour específica el valor del incremento de la hora de esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y 23. El valor
     * predeterminado es 1.
     *
     * @return stepHour
     */
    int stepHour() default -1; // 1;

    /**
     * minMinute específica el menor valor que pueden tomar los minutos en esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y
     * 59. El valor predeterminado es 0.
     *
     * @return minMinute
     */
    int minMinute() default -1; // 0;

    /**
     * maxMinute específica el mayor valor que pueden tomar los minutos en esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y
     * 59. El valor predeterminado es 59.
     *
     * @return maxMinute
     */
    int maxMinute() default -1; // 59;

    /**
     * stepMinute específica el valor del incremento de los minutos hora de esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y
     * 59. El valor predeterminado es 1.
     *
     * @return stepMinute
     */
    int stepMinute() default -1; // 1;

    /**
     * minSecond específica el menor valor que pueden tomar los segundos en esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y
     * 59. El valor predeterminado es 0.
     *
     * @return minSecond
     */
    int minSecond() default -1; // 0;

    /**
     * maxSecond específica el mayor valor que pueden tomar los segundos en esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y
     * 59. El valor predeterminado es 59.
     *
     * @return maxSecond
     */
    int maxSecond() default -1; // 59;

    /**
     * stepSecond específica el valor del incremento de los segundos hora de esta propiedad o parámetro. Su valor debe ser un número entero entre 0 y
     * 59. El valor predeterminado es 1.
     *
     * @return stepSecond
     */
    int stepSecond() default -1; // 1;

    /**
     * converter específica el nombre de un componente personalizado que permite convertir el valor de la propiedad o parámetro.
     *
     * @return converter
     */
    String converter() default "";

    /**
     * validator específica el nombre de un componente personalizado que permite validar el valor de la propiedad o parámetro.
     *
     * @return validator
     */
    String validator() default "";

}
