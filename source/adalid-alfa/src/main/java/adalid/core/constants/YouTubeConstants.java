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
public class YouTubeConstants {

    public static final String EMBED_YOUTUBE = TrustedSites.EMBED_YOUTUBE;

    public static final String YOUTUBE = TrustedSites.YOUTUBE;

    public static final String YOUTUBE_EMBED_CONVERTER = "convertidorYouTubeEmbed";

    public static final String YOUTUBE_EMBED_ENGLISH_SHORT_DESCRIPTION = ""
        + "Video provided by YouTube. "
        + "";

    public static final String YOUTUBE_EMBED_SPANISH_SHORT_DESCRIPTION = ""
        + "Vídeo provisto por YouTube. "
        + "";

    public static final String YOUTUBE_EMBED_ENGLISH_TOOLTIP = ""
        + "To insert a video, tap or click the Search button of this field to open YouTube. "
        + "Go to the video you want to embed. "
        + "Below the video, tap or click the \"Share\" button. "
        + "In the popup window, tap or click the \"Embed\" option. "
        + "A box will appear with the HTML code to embed the video. "
        + "Tap or click \"COPY\" to copy the code to the clipboard. "
        + "Return to this page and paste the copied code into this field. "
        + "";

    public static final String YOUTUBE_EMBED_SPANISH_TOOLTIP = ""
        + "Para insertar un vídeo, toque o clique el botón Buscar de este campo para abrir YouTube. "
        + "Vaya al vídeo que desea insertar. "
        + "Debajo del vídeo, toque o clique el botón \"Compartir\". "
        + "En la ventana emergente, toque o clique la opción \"Insertar\". "
        + "Aparecerá un cuadro con el código HTML para insertar el vídeo. "
        + "Toque o clique \"COPIAR\" para copiar el código al portapapeles. "
        + "Regrese a esta página y pegue el código copiado en este campo. "
        + "";

    public static final String YOUTUBE_EMBED_ENGLISH_DESCRIPTION = ""
        + YOUTUBE_EMBED_ENGLISH_SHORT_DESCRIPTION + YOUTUBE_EMBED_ENGLISH_TOOLTIP
        + "";

    public static final String YOUTUBE_EMBED_SPANISH_DESCRIPTION = ""
        + YOUTUBE_EMBED_SPANISH_SHORT_DESCRIPTION + YOUTUBE_EMBED_SPANISH_TOOLTIP
        + "";

}
