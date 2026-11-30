/*
 * Este programa es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos
 * de la licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Este programa se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA;
 * vea la licencia "GNU General Public License" para obtener mas informacion.
 */
package meta.entidad.comun.operacion.importacion;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.base.PersistentEnumerationEntityBase;

/**
 * @author Jorge Campins
 */
@EntityReferenceDisplay(style = EntityReferenceStyle.NAME)
@EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.CHARACTER_KEY_AND_NAME)
public class CodigoCaracteres extends PersistentEnumerationEntityBase {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public CodigoCaracteres(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
        /**/
        setLocalizedLabel(ENGLISH, "character set");
        setLocalizedLabel(SPANISH, "conjunto de caracteres");
        setLocalizedCollectionLabel(ENGLISH, "Character Sets");
        setLocalizedCollectionLabel(SPANISH, "Conjuntos de Caracteres");
        setLocalizedDescription(ENGLISH, "character set used to encode text files");
        setLocalizedDescription(SPANISH, "conjunto de caracteres utilizado para codificar archivos de texto");
        /**/
    }

    @DescriptionProperty
    @PropertyField(update = Kleenean.FALSE, responsivePriority = 6, table = Kleenean.TRUE, search = Kleenean.FALSE, overlay = Kleenean.FALSE)
    @StringField(maxLength = Project.STRING_FIELD_MAX_LENGTH)
    public StringProperty definicion;

    @Override
    protected void settleProperties() {
        super.settleProperties();
    }

    public Instance ISO_8859_1, US_ASCII, UTF_8, UTF_16, UTF_16BE, UTF_16LE, WINDOWS_1252;

    @Override
    protected void settleInstances() {
        super.settleInstances();
        /**/
        ISO_8859_1.newInstanceField(codigo, "ISO-8859-1", ENGLISH);
        ISO_8859_1.newInstanceField(codigo, "ISO-8859-1", SPANISH);
        ISO_8859_1.newInstanceField(definicion, "ISO-8859-1 is an ISO standard defining the encoding of the Spanish alphabet, "
            + "including diacritics (accented letters, ñ, ç) and special letters (ß, Ø), "
            + "necessary for writing many Western European languages.", ENGLISH);
        ISO_8859_1.newInstanceField(definicion, "ISO-8859-1 es una norma de la ISO que define la codificación del alfabeto español, "
            + "incluyendo los diacríticos (como letras acentuadas, ñ, ç), y letras especiales (como ß, Ø), "
            + "necesarios para la escritura de muchas de las lenguas originarias de Europa occidental.", SPANISH);
        /**/
        US_ASCII.newInstanceField(codigo, "US-ASCII", ENGLISH);
        US_ASCII.newInstanceField(codigo, "US-ASCII", SPANISH);
        US_ASCII.newInstanceField(definicion, "ASCII, an acronym for \"American Standard Code for Information Interchange\" "
            + ", "
            + "is a character encoding standard based on the Latin alphabet, as used in modern English.", ENGLISH);
        US_ASCII.newInstanceField(definicion, "ASCII, acrónimo inglés de \"American Standard Code for Information Interchange\" "
            + "(Código Estándar Americano para el Intercambio de Información), "
            + "es un código de caracteres basado en el alfabeto latino, tal como se usa en inglés moderno.", SPANISH);
        /**/
        UTF_8.newInstanceField(codigo, "UTF-8", ENGLISH);
        UTF_8.newInstanceField(codigo, "UTF-8", SPANISH);
        UTF_8.newInstanceField(definicion, "UTF-8 (8-bit Unicode Transformation Format) is a Unicode and ISO 10646 character encoding format "
            + "that uses variable-length symbols. "
            + "It is defined as a standard by RFC 3629 of the Internet Engineering Task Force (IETF).", ENGLISH);
        UTF_8.newInstanceField(definicion, "UTF-8 (8-bit Unicode Transformation Format) es un formato de codificación de caracteres Unicode e "
            + "ISO 10646 que utiliza símbolos de longitud variable. "
            + "Está definido como estándar por la <RFC 3629> de la Internet Engineering Task Force (IETF).", SPANISH);
        /**/
        UTF_16.newInstanceField(codigo, "UTF-16", ENGLISH);
        UTF_16.newInstanceField(codigo, "UTF-16", SPANISH);
        UTF_16.newInstanceField(definicion, "UTF-16, according to ISO/IEC 10646:2003, 'UCS Transformation Format for 16 Planes of Group 00', "
            + "is a UCS and Unicode character encoding using variable-length symbols. "
            + "It is officially defined in Annex C of ISO/IEC 10646:2003.", ENGLISH);
        UTF_16.newInstanceField(definicion, "UTF-16, que significa en ISO/IEC 10646:2003 \"UCS Transformation Format for 16 Planes of Group 00\", "
            + "es una forma de codificación de caracteres UCS y Unicode utilizando símbolos de longitud variable. "
            + "Está oficialmente definida en el Anexo C de la norma ISO/IEC 10646:2003.", SPANISH);
        /**/
        UTF_16BE.newInstanceField(codigo, "UTF-16BE", ENGLISH);
        UTF_16BE.newInstanceField(codigo, "UTF-16BE", SPANISH);
        UTF_16BE.newInstanceField(definicion, "UTF-16 Big-endian format. "
            + "In this format, bytes are stored from the most significant to the least significant, "
            + "exactly as numbers are usually represented, "
            + "with the first byte having the most weight.", ENGLISH);
        UTF_16BE.newInstanceField(definicion, "UTF-16, formato Big-endian. "
            + "En este formato se comienza almacenando del byte más al menos significativo, "
            + "exactamente igual que como solemos representar los números, "
            + "siendo el primer byte el que tiene más peso en la secuencia.", SPANISH);
        /**/
        UTF_16LE.newInstanceField(codigo, "UTF-16LE", ENGLISH);
        UTF_16LE.newInstanceField(codigo, "UTF-16LE", SPANISH);
        UTF_16LE.newInstanceField(definicion, "UTF-16 Little-endian format. "
            + "In this format, bytes are stored from the least significant to the most significant, "
            + "with the last byte having the most weight.", ENGLISH);
        UTF_16LE.newInstanceField(definicion, "UTF-16, formato Little-endian. "
            + "En este formato se comienza almacenando del byte menos al más significativo, "
            + "siendo el ultimo byte el que tiene más peso en la secuencia.", SPANISH);
        /**/
        WINDOWS_1252.newInstanceField(codigo, "WINDOWS-1252", ENGLISH);
        WINDOWS_1252.newInstanceField(codigo, "WINDOWS-1252", SPANISH);
        WINDOWS_1252.newInstanceField(definicion, "Windows-1252 is a Latin alphabet character encoding, used by default "
            + "when Unicode is not used in official Microsoft Windows components in English and some Western languages.", ENGLISH);
        WINDOWS_1252.newInstanceField(definicion, "Windows-1252 es una codificación de caracteres del alfabeto latino, usada por defecto "
            + "cuando unicode no se usa en los componentes oficiales de Microsoft Windows en inglés y en algunos lenguajes occidentales.", SPANISH);
        /**/
    }

}
