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
package adalid.util.velocity;

import adalid.commons.properties.PropertiesHandler;
import adalid.commons.util.FilUtils;
import adalid.util.Utility;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * CopyVelocityTemplate copia plantillas Velocity de Adalid al directorio de plantillas personalizadas del proyecto meta.
 * <p>
 * A diferencia de la mayoría de los generadores de código actualmente disponibles en el mercado, Adalid ha sido diseñado para permitirle construir
 * sus propios generadores, dándole total control sobre el proceso de generación y los documentos producidos. Además, también es posible personalizar
 * las plantillas utilizadas para generar la aplicación de manera individual para cada proyecto.
 * <p>
 * Adalid primero busca las plantillas en el subdirectorio {@code resources\velocity} del proyecto meta y luego en el subdirectorio
 * {@code source\development\resources\velocity} de Adalid. Por lo tanto, para personalizar una plantilla se debe copiar la plantilla que se desea
 * personalizar al proyecto meta para luego ajustarla según sea necesario.
 * <p>
 * Al copiar la plantilla, se debe conservar la estructura de directorios a partir de {@code source\development\resources\velocity}. Por ejemplo, para
 * personalizar una plantilla que se encuentra en {@code source\development\resources\velocity\templates\database\postgresql}, esta utilidad la
 * copiará al subdirectorio correspondiente en {@code resources\velocity\templates\database\postgresql} del proyecto meta.
 *
 * @author Jorge Campins
 */
public class CopyVelocityTemplate extends Utility {

    private static final Logger logger = LogManager.getLogger(CopyVelocityTemplate.class);

    public static void copy() {
        String workspaceFolder = FilUtils.getWorkspaceFolderPath();
        logger.info(workspaceFolder);
        logger.info(USER_DIR);
        File[] velocityFolders = PropertiesHandler.getVelocityFolders();
        for (File velocityFolder : velocityFolders) {
            logger.info(velocityFolder);
        }
        // 0. Filter velocityFolders to exclude those inside USER_DIR and those without a 'templates' subdirectory.
        String userDirAbsPath = new File(USER_DIR).getAbsolutePath();
        String workspaceAbsPath = workspaceFolder != null ? new File(workspaceFolder).getAbsolutePath() : null;
        List<FileWrapper> validTemplatesFolders = new ArrayList<>();
        if (velocityFolders != null) {
            for (File vf : velocityFolders) {
                if (vf != null && !vf.getAbsolutePath().startsWith(userDirAbsPath)) {
                    File templatesDir = new File(vf, "templates");
                    if (templatesDir.exists() && templatesDir.isDirectory()) {
                        String displayPath = templatesDir.getAbsolutePath();
                        if (workspaceAbsPath != null && displayPath.startsWith(workspaceAbsPath)) {
                            displayPath = StringUtils.removeStart(displayPath, workspaceAbsPath);
                            if (displayPath.startsWith(File.separator)) {
                                displayPath = displayPath.substring(File.separator.length());
                            }
                        }
                        validTemplatesFolders.add(new FileWrapper(templatesDir, displayPath));
                    }
                }
            }
        }
        if (validTemplatesFolders.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No valid templates folders found outside USER_DIR", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // 1. Open a dialog to select the templates folder from the filtered velocityFolders
        FileWrapper selectedWrapper = (FileWrapper) JOptionPane.showInputDialog(
            null,
            "Select a templates folder:",
            "Templates Folder",
            JOptionPane.QUESTION_MESSAGE,
            null,
            validTemplatesFolders.toArray(),
            validTemplatesFolders.get(0));
        if (selectedWrapper == null) {
            logger.info("No templates folder selected");
            return;
        }
        File templatesFolder = selectedWrapper.getFile();
        logger.info(templatesFolder);
        // 2. Open a dialog to select a template (a file with .vm extension) from the previously selected templates folder
        FileNameExtensionFilter vmFilter = new FileNameExtensionFilter("Velocity Templates", "vm");
        String selectedTemplatePath = chooseFile(templatesFolder.getAbsolutePath(), vmFilter);
        if (StringUtils.isBlank(selectedTemplatePath)) {
            logger.info("No template file selected");
            return;
        }
        File selectedTemplate = new File(selectedTemplatePath);
        logger.info(selectedTemplate);
        // 3. Copy the selected template to USER_DIR/resources/velocity/$subdir,
        //    where $subdir is equal to the template subdir in the previously selected templates folder
        String templatesAbsPath = templatesFolder.getAbsolutePath();
        String selectedTemplateAbsPath = selectedTemplate.getAbsolutePath();
        if (!selectedTemplateAbsPath.startsWith(templatesAbsPath)) {
            JOptionPane.showMessageDialog(null, "Selected file is not within the chosen templates folder", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String relativePath = StringUtils.removeStart(selectedTemplateAbsPath, templatesAbsPath);
        if (relativePath.startsWith(File.separator)) {
            relativePath = relativePath.substring(File.separator.length());
        }
        File destFile = new File(new File(USER_DIR, "resources/velocity/templates"), relativePath);
        File destFolder = destFile.getParentFile();
        if (destFolder != null && !destFolder.exists()) {
            destFolder.mkdirs();
        }
        try {
            logger.info(destFile.getAbsolutePath());
            Files.copy(selectedTemplate.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            JOptionPane.showMessageDialog(null, "Template successfully copied to:\n" + destFile.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            logger.error("Error copying template", e);
            JOptionPane.showMessageDialog(null, "Error copying template: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
