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
public class ImporterOperation {

    private final ProcessOperation processOperation;

    private final String name;

    private final ImportFileType type;

    public ImporterOperation(ProcessOperation po) {
        this.processOperation = po;
        this.name = po.getName();
        this.type = po instanceof FileImportOperation fio && fio.getSettings() instanceof ImportSettings is ? is.getImportFileType() : null;
    }

    public ProcessOperation getProcessOperation() {
        return processOperation;
    }

    public String getName() {
        return name;
    }

    public ImportFileType getType() {
        return type;
    }

}
