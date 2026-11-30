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
package adalid.core.importers;

import adalid.core.ProcessOperation;

/**
 * @author Jorge Campins
 */
public class CsvImportSettings extends FileImportSettings<CsvImportSettings> {

    @Deprecated(since = "7.0", forRemoval = true)
    public static CsvImportSettings of() {
        error("CsvImportSettings.of() has been deprecated; use CsvImportSettings.of(this) in operations that implement CsvImportOperation");
        return of(null);
    }

    public static CsvImportSettings of(ProcessOperation operation) {
        return new CsvImportSettings(operation);
    }

    private CsvImportSettings(ProcessOperation operation) {
        super(operation, CsvImportOperation.class);
    }

    @Override
    public final ImportFileType getImportFileType() {
        return ImportFileType.CSV;
    }

    private char separator;

    public char getSeparator() {
        return fairSeparatorAndQuotePair() ? separator : 0;
    }

    public CsvImportSettings setSeparator(char separator) {
        if (asciiPunctuationMark(separator)) {
            this.separator = separator;
        } else {
            this.separator = 0;
            error("separator of " + getOperationFullName() + " is not an ASCII punctuation mark");
        }
        return this;
    }

    private char quoteChar;

    public char getQuoteChar() {
        return fairSeparatorAndQuotePair() ? quoteChar : 0;
    }

    public CsvImportSettings setQuoteChar(char quoteChar) {
        if (asciiPunctuationMark(quoteChar)) {
            this.quoteChar = quoteChar;
        } else {
            this.quoteChar = 0;
            error("quote character of " + getOperationFullName() + " is not an ASCII punctuation mark");
        }
        return this;
    }

    private boolean fairSeparatorAndQuotePair() {
        if ((separator == 0 && quoteChar == 0) || isValidSeparatorAndQuotePair()) {
            return true;
        }
        error("separator and quote character of " + getOperationFullName() + " are not distinct ASCII punctuation marks");
        return false;
    }

    private boolean asciiPunctuationMark(char c) {
        return c > 32 && c < 127 && !Character.isLetterOrDigit(c);
    }

    public boolean isValidSeparatorAndQuotePair() {
        return separator != 0 && quoteChar != 0 && separator != quoteChar;
    }

    private boolean skipFirstLine;

    public boolean isSkipFirstLine() {
        return skipFirstLine;
    }

    public CsvImportSettings setSkipFirstLine(boolean skip) {
        this.skipFirstLine = skip;
        return this;
    }

}
