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
package adalid.core.constants;

import adalid.core.TrustedSites;

/**
 * @author Jorge Campins
 */
public class GoogleCalendarConstants {

    public static final String EMBED_CALENDAR = TrustedSites.EMBED_CALENDAR;

    public static final String GOOGLE_CALENDAR = TrustedSites.GOOGLE_CALENDAR;

    public static final String GOOGLE_CALENDAR_EMBED_CONVERTER = "convertidorGoogleCalendarEmbed";

    public static final String GOOGLE_CALENDAR_EMBED_ENGLISH_SHORT_DESCRIPTION = ""
        + "Calendar provided by Google. "
        + "";

    public static final String GOOGLE_CALENDAR_EMBED_SPANISH_SHORT_DESCRIPTION = ""
        + "Calendario provisto por Google. "
        + "";

    public static final String GOOGLE_CALENDAR_EMBED_ENGLISH_TOOLTIP = ""
        + "To insert a calendar, tap or click the Search button of this field to open Google Calendar. "
        + "On the left side, locate the calendar you want to insert. "
        + "Hover over the calendar name and tap or click the three-dot menu. "
        + "From the menu, select \"Settings and sharing\". "
        + "In the settings page, scroll down to the section \"Integrate calendar\" and tap or click the \"Customize\" button. "
        + "Select items to display, default view, first day of the week, language, and time zone. "
        + "Copy the code that appears in the \"Embed Code\" box. "
        + "Return to this page and paste the copied code into this field. "
        + "";

    public static final String GOOGLE_CALENDAR_EMBED_SPANISH_TOOLTIP = ""
        + "Para insertar un calendario, toque o clique el botón Buscar de este campo para abrir Google Calendar. "
        + "En el lado izquierdo, ubique el calendario que desea insertar. "
        + "Coloque el puntero sobre el nombre del calendario y toque o clique el menú de tres puntos. "
        + "En el menú, seleccione \"Configuración y uso compartido\". "
        + "En la página de configuración, desplácese hasta la sección \"Integrar calendario\" y toque o clique el botón \"Personalizar\". "
        + "Seleccione los elementos a mostrar, la vista predeterminada, el primer día de la semana, el idioma y la zona horaria. "
        + "Copie el código que aparece en el cuadro \"Incorporar código\". "
        + "Regrese a esta página y pegue el código copiado en este campo. "
        + "";

    public static final String GOOGLE_CALENDAR_EMBED_ENGLISH_DESCRIPTION = ""
        + GOOGLE_CALENDAR_EMBED_ENGLISH_SHORT_DESCRIPTION + GOOGLE_CALENDAR_EMBED_ENGLISH_TOOLTIP
        + "";

    public static final String GOOGLE_CALENDAR_EMBED_SPANISH_DESCRIPTION = ""
        + GOOGLE_CALENDAR_EMBED_SPANISH_SHORT_DESCRIPTION + GOOGLE_CALENDAR_EMBED_SPANISH_TOOLTIP
        + "";

}
