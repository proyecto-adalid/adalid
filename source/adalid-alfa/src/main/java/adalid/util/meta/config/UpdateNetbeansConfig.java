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
package adalid.util.meta.config;

import adalid.commons.util.FilUtils;
import adalid.util.Utility;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * UpdateNetbeansConfig sirve para actualizar la versión de la plataforma Java (JDK) en los archivos nb-configuration.xml de NetBeans. Modifica la
 * propiedad netbeans.hint.jdkPlatform en el meta-proyecto actual y en los módulos de los proyectos generados según los alias especificados. Solicita
 * la versión del JDK al usuario mediante un input dialog y pide confirmación mediante un confirm dialog antes de aplicar los cambios.
 *
 * @author Jorge Campins
 */
public class UpdateNetbeansConfig extends Utility {

    private static final Logger logger = LogManager.getLogger(UpdateNetbeansConfig.class);

    private static final String configuration = "nb-configuration.xml";

    private static final String jdkPlatform = "netbeans.hint.jdkPlatform";

    private static final String jdkPlatformRegex = Pattern.quote(jdkPlatform);

    /**
     * Inicia el proceso de actualización de la plataforma Java para el último proyecto generado.
     */
    public static void updateJDKPlatform() {
        String alias = null;
        updateJDKPlatform(alias);
    }

    /**
     * Inicia el proceso de actualización de la plataforma Java para uno o más proyectos específicos.
     *
     * @param aliases arreglo o lista variable con los alias de los proyectos generados a actualizar
     */
    public static void updateJDKPlatform(String... aliases) {
        Set<String> set = new LinkedHashSet<>();
        if (aliases != null) {
            for (String alias : aliases) {
                if (StringUtils.isNotBlank(alias)) {
                    set.add(alias.trim());
                }
            }
        }
        if (set.isEmpty()) {
            error(null, "No se pudo obtener un alias de proyecto para actualizar");
            return;
        }
        String version = getVersion();
        if (version == null) {
            return;
        }
        File workspace = getWorkspace();
        if (workspace == null) {
            return;
        }
        for (String alias : set) {
            File project = getProject(alias, workspace);
            if (project == null) {
                continue;
            }
            updateJDKPlatform(alias, version, workspace, project);
        }
    }

    /**
     * Inicia el proceso de actualización de la plataforma Java para un proyecto específico. Localiza los archivos nb-configuration.xml del
     * meta-proyecto y de la estructura de módulos del proyecto generado.
     *
     * @param alias alias del proyecto generado a actualizar; si es nulo o vacío, utiliza el alias del último proyecto ejecutado
     */
    public static void updateJDKPlatform(String alias) {
        alias = getAlias(alias);
        if (alias == null) {
            return;
        }
        String version = getVersion();
        if (version == null) {
            return;
        }
        File workspace = getWorkspace();
        if (workspace == null) {
            return;
        }
        File project = getProject(alias, workspace);
        if (project == null) {
            return;
        }
        updateJDKPlatform(alias, version, workspace, project);
    }

    /**
     * Inicia el proceso de actualización de la plataforma Java para un proyecto específico. Localiza los archivos nb-configuration.xml del
     * meta-proyecto y de la estructura de módulos del proyecto generado.
     *
     * @param alias alias del proyecto generado a actualizar; si es nulo o vacío, utiliza el alias del último proyecto ejecutado
     */
    private static void updateJDKPlatform(String alias, String version, File workspace, File project) {
        String jdk = "JDK_" + version;
        File userDir = new File(USER_DIR);
        List<File> files = new ArrayList<>();
        files.add(new File(userDir, configuration));
        files.add(new File(project, configuration));
        String[] suffixes = {"ear", "ejb", "lib", "resources", "web", "web-api"};
        for (String y : suffixes) {
            File xyDir = new File(project, alias + "-" + y);
            files.add(new File(xyDir, configuration));
        }
        List<File> existingFiles = new ArrayList<>();
        for (File file : files) {
            if (file.isFile()) {
                existingFiles.add(file);
            } else {
                logger.error("Archivo no encontrado: " + wsless(file, workspace));
            }
        }
        if (existingFiles.isEmpty()) {
            warn(null, "No se encontraron archivos " + configuration + " para actualizar");
            return;
        }
        String pdq = "Se actualizarán los archivos " + configuration + " de los subdirectorios de\n" + workspace.getAbsolutePath();
        StringBuilder sb = new StringBuilder(pdq + "\n\n");
        for (File file : existingFiles) {
            sb.append(subdir(file, workspace)).append("\n");
        }
        sb.append("\n¿Desea continuar?");
        if (!showConfirmDialog(sb.toString(), "Confirmar Actualización a " + jdk)) {
            logger.info("Actualización cancelada por el usuario");
            return;
        }
        int updatedCount = 0;
        for (File file : existingFiles) {
            if (updateJdkPlatform(jdk, file, workspace)) {
                updatedCount++;
            }
        }
        info("Actualización Completada", "Se actualizaron " + updatedCount + " archivos " + configuration + " a " + jdk);
    }

    private static String getAlias(String alias) {
        alias = StringUtils.trimToNull(alias);
        if (alias != null) {
            return alias;
        }
        alias = getLastExecutedProjectAlias();
        if (StringUtils.isNotBlank(alias)) {
            return alias;
        }
        error(null, "No se pudo obtener el alias del último proyecto generado");
        return null;
    }

    private static String getVersion() {
        final String message = "Seleccione la versión del JDK:";
        final String title = "Actualizar Plataforma Java";
        final String[] options = {"25", "21"};
        String version = (String) JOptionPane.showInputDialog(null, message, title, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if (StringUtils.isNotBlank(version)) {
            return version;
        }
        logger.info("Actualización cancelada por el usuario");
        return null;
    }

    private static File getWorkspace() {
        String workspaceFolderPath = FilUtils.getWorkspaceFolderPath();
        if (StringUtils.isBlank(workspaceFolderPath)) {
            return null;
        }
        File workspace = new File(workspaceFolderPath);
        if (workspace.isDirectory()) {
            return workspace;
        }
        error(null, "No se pudo obtener el directorio de trabajo (workspace)");
        return null;
    }

    private static File getProject(String alias, File workspace) {
        File project = new File(workspace, alias + FILE_SEP + "source" + FILE_SEP + alias);
        if (project.isDirectory()) {
            return project;
        }
        error(null, "No existe el directorio " + project.getAbsolutePath());
        return null;
    }

    private static boolean updateJdkPlatform(String jdk, File file, File workspace) {
        try {
            Path path = file.toPath();
            String content = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
            String regex = "<" + jdkPlatformRegex + ">.*?</" + jdkPlatformRegex + ">";
            String replacement = "<" + jdkPlatform + ">" + jdk + "</" + jdkPlatform + ">";
            String updated = content.replaceAll(regex, replacement);
            if (!content.equals(updated)) {
                Files.write(path, updated.getBytes(StandardCharsets.UTF_8));
                logger.info("Actualizado: " + wsless(file, workspace));
                return true;
            } else {
                logger.info("Sin cambios (ya actualizado o sin el tag): " + wsless(file, workspace));
            }
        } catch (IOException e) {
            logger.error("Error actualizando: " + wsless(file, workspace), e);
        }
        return false;
    }

    private static String subdir(File file, File workspace) {
        return StringUtils.removeStart(StringUtils.substringBeforeLast(file.getAbsolutePath(), FILE_SEP), workspace.getAbsolutePath());
    }

    private static String wsless(File file, File workspace) {
        return StringUtils.removeStart(file.getAbsolutePath(), workspace.getAbsolutePath());
    }

    private static void info(String title, String message) {
        logger.info(message);
        JOptionPane.showMessageDialog(null, message, StringUtils.defaultIfBlank(title, "Información"), JOptionPane.INFORMATION_MESSAGE);
    }

    private static void warn(String title, String message) {
        logger.warn(message);
        JOptionPane.showMessageDialog(null, message, StringUtils.defaultIfBlank(title, "Advertencia"), JOptionPane.WARNING_MESSAGE);
    }

    private static void error(String title, String message) {
        logger.error(message);
        JOptionPane.showMessageDialog(null, message, StringUtils.defaultIfBlank(title, "Error"), JOptionPane.ERROR_MESSAGE);
    }

}
