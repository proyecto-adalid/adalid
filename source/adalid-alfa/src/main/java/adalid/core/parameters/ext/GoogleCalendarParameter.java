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
package adalid.core.parameters.ext;

import adalid.core.constants.GoogleCalendarConstants;
import adalid.core.enums.EmbeddedDocumentStyle;
import adalid.core.enums.EmbeddedDocumentType;
import adalid.core.parameters.StringParameter;

/**
 * @author Jorge Campins
 */
public class GoogleCalendarParameter extends StringParameter {

    {
        /**/
        setEmbeddedDocumentStyle(EmbeddedDocumentStyle.UNSPECIFIED);
        setEmbeddedDocumentType(EmbeddedDocumentType.IFRAME);
        setEmbeddedDocumentURLs(GoogleCalendarConstants.EMBED_CALENDAR);
        setSearchURL(GoogleCalendarConstants.GOOGLE_CALENDAR);
        setSpecialConverterName(GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_CONVERTER);
        /**/
        setLocalizedDescription(ENGLISH, GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_ENGLISH_DESCRIPTION);
        setLocalizedDescription(SPANISH, GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_SPANISH_DESCRIPTION);
        setLocalizedShortDescription(ENGLISH, GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_ENGLISH_SHORT_DESCRIPTION);
        setLocalizedShortDescription(SPANISH, GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_SPANISH_SHORT_DESCRIPTION);
        setLocalizedTooltip(ENGLISH, GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_ENGLISH_TOOLTIP);
        setLocalizedTooltip(SPANISH, GoogleCalendarConstants.GOOGLE_CALENDAR_EMBED_SPANISH_TOOLTIP);
        /**/
    }

}
