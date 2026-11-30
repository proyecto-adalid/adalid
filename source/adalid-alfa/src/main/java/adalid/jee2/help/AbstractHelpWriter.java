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
package adalid.jee2.help;

import adalid.core.Project;
import adalid.core.jee.JavaWebProject;

import static adalid.commons.util.MarkupUtils.*;

/**
 * @author Jorge Campins
 * @deprecated scheduled for removal in version 7.1.0; use {@link adalid.core.ResourceReader#readHtml} instead.
 */
@Deprecated(since = "7.0", forRemoval = false)
public abstract class AbstractHelpWriter extends AbstractHelpProvider implements JavaWebProject {

    protected static final String directory = "/faces/resources/help/base/";

    protected static final String iux = b(i("x")), not = b("!"), star = b("*");

    private final Project currentProject;

    private final JavaWebProject javaWebProject;

    public AbstractHelpWriter() {
        this(null);
    }

    public AbstractHelpWriter(Project project) {
        currentProject = project;
        javaWebProject = project instanceof JavaWebProject ? (JavaWebProject) project : null;
    }

    protected String getAlias() {
        return currentProject == null ? "${project.alias}" : currentProject.getAlias();
    }

    // <editor-fold defaultstate="collapsed" desc="JavaWebProject">
    @Override
    public boolean isMultiApplication() {
        return javaWebProject != null && javaWebProject.isMultiApplication();
    }

    @Override
    public boolean isRoleWebAppDissociationAllowed() {
        return javaWebProject != null && javaWebProject.isRoleWebAppDissociationAllowed();
    }

    @Override
    public String getEarProjectName() {
        return javaWebProject == null ? "${project.earProjectName}" : javaWebProject.getEarProjectName();
    }

    @Override
    public String getEjbProjectName() {
        return javaWebProject == null ? "${project.ejbProjectName}" : javaWebProject.getEjbProjectName();
    }

    @Override
    public String getWebProjectName() {
        return javaWebProject == null ? "${project.webProjectName}" : javaWebProject.getWebProjectName();
    }

    @Override
    public String getWebApiProjectName() {
        return javaWebProject == null ? "${project.webApiProjectName}" : javaWebProject.getWebApiProjectName();
    }

    @Override
    public String getWebPageFileDirectory() {
        return javaWebProject == null ? "${project.webPageFileDirectory}" : javaWebProject.getWebPageFileDirectory();
    }

    @Override
    public String getWebPageFileExtension() {
        return javaWebProject == null ? "${project.webPageFileExtension}" : javaWebProject.getWebPageFileExtension();
    }

    @Override
    public String getWebRequestServletPath() {
        return javaWebProject == null ? "${project.webRequestServletPath}" : javaWebProject.getWebRequestServletPath();
    }
    // </editor-fold>

}
