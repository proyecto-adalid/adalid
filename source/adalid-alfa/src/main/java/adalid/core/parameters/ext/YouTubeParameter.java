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

import adalid.core.constants.YouTubeConstants;
import adalid.core.enums.EmbeddedDocumentStyle;
import adalid.core.enums.EmbeddedDocumentType;
import adalid.core.parameters.StringParameter;

/**
 * @author Jorge Campins
 */
public class YouTubeParameter extends StringParameter {

    {
        /**/
        setEmbeddedDocumentStyle(EmbeddedDocumentStyle.UNSPECIFIED);
        setEmbeddedDocumentType(EmbeddedDocumentType.IFRAME);
        setEmbeddedDocumentURLs(YouTubeConstants.EMBED_YOUTUBE);
        setSearchURL(YouTubeConstants.YOUTUBE);
        setSpecialConverterName(YouTubeConstants.YOUTUBE_EMBED_CONVERTER);
        /**/
        setLocalizedDescription(ENGLISH, YouTubeConstants.YOUTUBE_EMBED_ENGLISH_DESCRIPTION);
        setLocalizedDescription(SPANISH, YouTubeConstants.YOUTUBE_EMBED_SPANISH_DESCRIPTION);
        setLocalizedShortDescription(ENGLISH, YouTubeConstants.YOUTUBE_EMBED_ENGLISH_SHORT_DESCRIPTION);
        setLocalizedShortDescription(SPANISH, YouTubeConstants.YOUTUBE_EMBED_SPANISH_SHORT_DESCRIPTION);
        setLocalizedTooltip(ENGLISH, YouTubeConstants.YOUTUBE_EMBED_ENGLISH_TOOLTIP);
        setLocalizedTooltip(SPANISH, YouTubeConstants.YOUTUBE_EMBED_SPANISH_TOOLTIP);
        /**/
    }

}
