/*
 * Copyright 2017-2026 Jorge Campins y David Uzcategui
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
package adalid.core.routines;

import adalid.commons.util.*;
import adalid.core.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.operations.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * @author Jorge Campins
 */
public abstract class UserRoutine {

    private static final Logger logger = LogManager.getLogger(UserRoutine.class);

    public static final String HTML_ROOT = ResourceReader.HTML_ROOT + "meta/rutina/";

    public static final String HTML_TYPE = ResourceReader.HTML_TYPE;

    public static final int MAX_CODE_LENGTH = 30;

    public static final int MAX_NAME_LENGTH = 100;

    public static final int MAX_VARIABLE_NAME_LENGTH = 50;

    public static final int MAX_STEP_NAME_LENGTH = 50;

    public UserRoutine() {
        _project = TLC.getProject();
        _simple = getClass().getSimpleName();
        _id = 0 - LongUtils.getNewId();
        initialise();
    }

    private final Project _project;

    private final String _simple;

    private final Long _id;

    public Long getId() {
        return _id;
    }

    private String _code, _defaultCode;

    public String getCode() {
        return _code == null ? _defaultCode : _code.startsWith("/") ? _code : "/" + _code;
    }

    /**
     * El método setCode se utiliza para establecer el código de la rutina de usuario.
     *
     * @param code código de la rutina
     */
    public void setCode(String code) {
        _code = StringUtils.trimToNull(code);
    }

    private String _name, _defaultName;

    public String getName() {
        return _name == null ? _defaultName : _name;
    }

    /**
     * El método setName se utiliza para establecer el nombre de la rutina de usuario.
     * <p>
     * Al asignar el nombre, si no se ha establecido un código explícito mediante {@link #setCode(String)}, el framework deriva automáticamente un
     * código predeterminado anteponiendo una barra y sustituyendo los espacios por barras (por ejemplo, {@code "Agregar Rutina"} genera el código
     * {@code "/Agregar/Rutina"}).
     *
     * @param name nombre de la rutina
     */
    public void setName(String name) {
        _name = StringUtils.trimToNull(name);
        if (_name != null) {
            _defaultCode = "/" + _name.replace(' ', '/');
        }
    }

    private String _description;

    public String getDescription() {
        return _description == null || _descriptionName != null ? _description : StringEscapeUtils.escapeHtml(_description);
    }

    /**
     * El método setDescription se utiliza para establecer la descripción o instrucciones generales de la rutina de usuario mediante una cadena de
     * texto o fragmento HTML en línea.
     * <p>
     * Para descripciones extensas, estructuradas con listas o formateadas con estilos enriquecidos, se recomienda utilizar un archivo HTML externo
     * mediante {@link #setDescriptionName(String)}.
     *
     * @param description descripción o texto de la rutina
     * @return esta instancia de rutina de usuario (fluent)
     */
    public UserRoutine setDescription(String description) {
        _description = StringUtils.trimToNull(description);
        return this;
    }

    private String _descriptionName;

    public String getDescriptionName() {
        return _descriptionName;
    }

    /**
     * El método setDescriptionName se utiliza para establecer el nombre del recurso externo (archivo HTML) que contiene la descripción o
     * instrucciones enriquecidas de la rutina de usuario.
     * <p>
     * El archivo HTML debe ubicarse en el subdirectorio {@code html/meta/rutina/{nombre_clase_rutina}} dentro de {@code src/main/resources}, donde
     * {@code {nombre_clase_rutina}} corresponde al nombre simple de la clase Java de la rutina.
     * <p>
     * La extensión {@code .html} se infiere automáticamente si se omite.
     *
     * @param descriptionName nombre del archivo o recurso HTML de descripción (con o sin extensión .html)
     * @return esta instancia de rutina de usuario (fluent)
     */
    public UserRoutine setDescriptionName(String descriptionName) {
        _descriptionName = StringUtils.trimToNull(descriptionName);
        return this;
    }

    private final Map<String, UserRoutineVariable> _variables = new LinkedHashMap<>();

    public Map<String, UserRoutineVariable> getVariables() {
        return Collections.unmodifiableMap(_variables);
    }

    private final Map<Integer, UserRoutineStep> _steps = new LinkedHashMap<>();

    public Map<Integer, UserRoutineStep> getSteps() {
        return Collections.unmodifiableMap(_steps);
    }

    private boolean _invalid;

    public boolean isInvalid() {
        return _invalid;
    }

    public boolean isValid() {
        return !isInvalid();
    }

    private boolean _unavailable;

    public boolean isUnavailable() {
        return _unavailable;
    }

    /**
     * Método para definir la rutina.
     */
    private void initialise() {
        logger.trace("initialise " + _simple);
        if (_project == null) {
            throw new InstantiationError("project is null");
        }
        settleAttributes();
        settleVariables();
        settleSteps();
        finalise();
    }

    /**
     * Método para complementar y validar la definición de la rutina.
     */
    private void finalise() {
        logger.trace("finalise " + _simple);
        checkLengths();
        finaliseDescription();
        for (UserRoutineVariable variable : _variables.values()) {
            checkLengths(variable);
            finaliseDescription(variable);
        }
        for (UserRoutineStep step : _steps.values()) {
            checkLengths(step);
            if (step.getEntity() != null && finalise(step)) {
                check(step);
            }
        }
    }

    private void checkLengths() {
        String code = getCode();
        if (code != null && code.length() > MAX_CODE_LENGTH) {
            warn("code \"" + code + "\" has more than " + MAX_CODE_LENGTH + " characters and will be truncated");
        }
        String name = getName();
        if (name != null && name.length() > MAX_NAME_LENGTH) {
            warn("name \"" + name + "\" has more than " + MAX_NAME_LENGTH + " characters and will be truncated");
        }
    }

    private void checkLengths(UserRoutineVariable variable) {
        String name = variable.getName();
        if (name != null && name.length() > MAX_VARIABLE_NAME_LENGTH) {
            warn(variable, "variable name \"" + name + "\" has more than " + MAX_VARIABLE_NAME_LENGTH + " characters and will be truncated");
        }
    }

    private void checkLengths(UserRoutineStep step) {
        String name = step.getName();
        if (name != null && name.length() > MAX_STEP_NAME_LENGTH) {
            warn(step, "step name \"" + name + "\" has more than " + MAX_STEP_NAME_LENGTH + " characters and will be truncated");
        }
    }

    private void finaliseDescription() {
        String name = StringUtils.trimToNull(_descriptionName);
        if (name != null) {
            String desc = readDescription(name);
            if (desc == null) {
                error("description file " + getResourceName(name) + " could not be read");
            } else {
                _description = desc;
            }
        }
    }

    private void finaliseDescription(UserRoutineVariable variable) {
        String name = StringUtils.trimToNull(variable.getDescriptionName());
        if (name != null) {
            String desc = readDescription(name);
            if (desc == null) {
                error(variable, "description file " + getResourceName(name) + " could not be read");
            } else {
                variable.setDescription(desc);
            }
        }
    }

    private boolean finalise(UserRoutineStep step) {
        finaliseDescription(step);
        if (step.getOperationClass() instanceof Class<? extends Operation> clazz) {
            return finalise(step, clazz);
        }
        if (step.getOperationType() instanceof BasicDatabaseOperationType type) {
            return finalise(step, type);
        }
        return error(step, "neither operation class nor a valid operation type was specified");
    }

    private void finaliseDescription(UserRoutineStep step) {
        String name = StringUtils.trimToNull(step.getDescriptionName());
        if (name != null) {
            String desc = readDescription(name);
            if (desc == null) {
                error(step, "description file " + getResourceName(name) + " could not be read");
            } else {
                step.setDescription(desc);
            }
        }
    }

    private String readDescription(String descriptionName) {
        String name = getResourceName(descriptionName);
        InputStream stream = getResourceAsStream(name);
        if (stream == null) {
            return null;
        }
        try (InputStream is = stream) {
            return StringUtils.trimToNull(new String(is.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            logger.error("error reading " + name + ": " + e.getMessage(), e);
            return null;
        }
    }

    private String getResourceName(String name) {
        return HTML_ROOT + _simple + "/" + (name.endsWith(HTML_TYPE) ? name : name + HTML_TYPE);
    }

    private InputStream getResourceAsStream(String name) {
        InputStream stream = XS2.getResourceAsStream(name, getClass().getClassLoader());
        return stream != null ? stream : XS2.getResourceAsStream(name, Thread.currentThread().getContextClassLoader());
    }

    private boolean finalise(UserRoutineStep step, Class<? extends Operation> clazz) {
        Entity entity = step.getEntity();
        String entityName = entity.getName();
        Operation op = entity.getOperation(clazz);
        if (op == null) {
            String name = clazz.getName();
            String opName = name.contains("$") ? StringUtils.substringAfterLast(name, ".") : name;
            return error(step, "operation class " + opName + " is not an operation of entity " + entityName);
        }
        if (op.getOperationAccess() == OperationAccess.PRIVATE) {
            return error(step, "operation class " + clazz.getSimpleName() + " is a private operation of entity " + entityName);
        }
        step.setOperation(op);
        if (isForeign(entity)) {
            return false;
        }
        step.setDisplayType(StepDisplayType.PROCESSING_CONSOLE);
        return setDisplay(step, DisplayMode.PROCESSING, DisplayFormat.CONSOLE);
    }

    private boolean finalise(UserRoutineStep step, BasicDatabaseOperationType type) {
        Entity entity = step.getEntity();
        String entityName = entity.getName();
        Operation op = getOperation(step, type);
        if (op == null) {
            return error(step, "could not resolve " + type + " operation on entity " + entityName);
        }
        if (type == BasicDatabaseOperationType.DELETE) {
            return error(step, "Operation type is DELETE; such operations are not allowed in routines");
        }
        if (op.getOperationAccess() == OperationAccess.PRIVATE) {
            return error(step, type + " is a private operation of entity " + entityName);
        }
        step.setOperation(op);
        if (step.getDisplayType() == null) {
            return error(step, "unspecified display type");
        }
        if (isForeign(entity)) {
            return false;
        }
        return step.getMasterClass() instanceof Class<? extends Entity> masterClass
            ? setDisplay(step, masterClass)
            : setDisplay(step, step.getDisplayType());
    }

    private Operation getOperation(UserRoutineStep step, BasicDatabaseOperationType type) {
        return step.getEntity() instanceof PersistentEntity pent ? switch (type) {
            case SELECT ->
                pent.isSelectEnabled() ? pent.getSelectOperation() : null;
            case INSERT ->
                pent.isInsertEnabled() ? pent.getInsertOperation() : null;
            case UPDATE ->
                pent.isUpdateEnabled() ? pent.getUpdateOperation() : null;
            case DELETE ->
                pent.getDeleteOperation(); // DO NOT check isDeleteEnabled() so every DELETE operation is rejected later
            default ->
                null;
        } : null;
    }

    private boolean setDisplay(UserRoutineStep step, Class<? extends Entity> masterClass) {
        Entity entity = step.getEntity();
        String entityName = entity.getName();
        Entity master = _project.getEntity(masterClass);
        if (master == null) {
            return error(step, "master entity class " + masterClass.getSimpleName() + " does not belong to this project");
        }
        step.setMaster(master);
        String refName = step.getReferenceName();
        if (step.getReferenceName() == null) {
            return error(step, "master-detail reference is null");
        }
        if (isForeign(master)) {
            return false;
        }
        StepDisplayType displayType = step.getDisplayType();
        if (displayType == StepDisplayType.WRITING_DETAIL && step.isImplicitDisplayType() && step.noMasterDetailView()) {
            step.setDisplayType(StepDisplayType.WRITING_TABLE);
        }
        DisplayMode mode = step.getDisplayMode();
        DisplayFormat format = step.getDisplayFormat();
        if (entity.getProperty(refName) instanceof EntityReference eref) {
            if (masterClass.equals(eref.getDataClass())) {
                step.setEntityReference(eref);
                Display display = _project.getDisplayOf(entity, master, eref, mode, format);
                if (display == null) {
                    return error(step, mode + " " + format + " by " + eref + " display for entity " + entityName + " was not found");
                }
                step.setDisplay(display);
                return true;
            }
            return error(step, "master-detail reference " + refName + " does not match entity " + masterClass.getSimpleName());
        }
        return error(step, "master-detail reference " + refName + " is not a valid entity reference");
    }

    private boolean setDisplay(UserRoutineStep step, StepDisplayType displayType) {
        if (displayType == StepDisplayType.WRITING_DETAIL && step.isImplicitDisplayType() && step.noEntityDetailView()) {
            step.setDisplayType(StepDisplayType.WRITING_TABLE);
        }
        DisplayMode mode = step.getDisplayMode();
        DisplayFormat format = step.getDisplayFormat();
        return setDisplay(step, mode, format);
    }

    private boolean setDisplay(UserRoutineStep step, DisplayMode mode, DisplayFormat format) {
        Entity entity = step.getEntity();
        String entityName = entity.getName();
        Display display = _project.getDisplayOf(entity, mode, format);
        if (display == null) {
            return error(step, mode + " " + format + " display for entity " + entityName + " was not found");
        }
        step.setDisplay(display);
        return true;
    }

    private boolean isForeign(Entity entity) {
        boolean foreign = _project.isMultiApplication() && entity != null && !entity.isApplicationDefaultLocation();
        if (foreign) {
            logger.debug("routine " + _simple + ": " + entity + " is a foreign entity");
            _invalid = true;
            _unavailable = true;
        }
        return foreign;
    }

    private void check(UserRoutineStep step) {
        Operation op = step.getOperation();
        Entity master = step.getMaster();
        StepDisplayType type = step.getDisplayType();
        UserRoutineVariable input = step.getInput();
        UserRoutineVariable output = step.getOutput();
        /**/
        if (type != null) {
            String message = op.getClass().getSimpleName() + " is not allowed in a " + type + " page";
            switch (type) {
                case READING_TABLE -> {
                    if (!(op instanceof SelectOperation)) {
                        error(step, message);
                    }
                }
                case WRITING_TABLE -> {
                    if (!(op instanceof SelectOperation || op instanceof InsertOperation)) {
                        error(step, message);
                    }
                }
                case WRITING_DETAIL -> {
                    if (!(op instanceof InsertOperation || op instanceof UpdateOperation)) {
                        error(step, message);
                    }
                }
                case PROCESSING_CONSOLE -> {
                    if (!(op instanceof ExportOperation || op instanceof ReportOperation || op instanceof ProcessOperation)) {
                        error(step, message);
                    }
                }
            }
        }
        /**/
        if (!(step.getOperationType() != BasicDatabaseOperationType.UPDATE || master == null)) {
            error(step, step.getDisplay().getName() + " is an UPDATE operation; such operations are not allowed on a Master/Detail view");
        }
        /**/
        boolean requiresInput = master != null || op instanceof UpdateOperation;
        boolean allowsInput = master != null || op.isInstanceOperation();
        if (requiresInput && input == null) { // check1031
            error(step, "input variable must be specified if the page is Master/Detail or the operation is Update");
        } else if (!(allowsInput || input == null)) { // check1032
            error(step, "input variable can be specified only if the page is Master/Detail or the operation is an instance operation");
        }
        /**/
        if (input != null) {
            Class<? extends Entity> clazz = op.isInstanceOperation() ? step.getEntityClass() : step.getMasterClass();
            if (clazz != null && !clazz.equals(input.getEntityClass())) {
                error(step, "input variable " + input.getName() + " is not an instance of entity " + clazz.getSimpleName());
            }
            if (!isPreviousOutput(input, step.getNumber())) {
                error(step, "input variable " + input.getName() + " is not the output variable of a previous step");
            }
        }
        /**/
        boolean producesOutput = op.isConstructor() || op instanceof SelectOperation;
        boolean containsOutput = output != null;
        if (producesOutput != containsOutput) {
            error(step, "output variable must be specified if and only if the operation is a constructor or a select operation");
        }
        /**/
        if (output != null) {
            Class<? extends Entity> clazz = op instanceof ProcessOperation pop && pop.getConstructionType() != null ? pop.getConstructionType() : step.getEntityClass();
            if (clazz != null && !clazz.equals(output.getEntityClass())) {
                error(step, "output variable " + output.getName() + " is not an instance of entity " + clazz.getSimpleName());
            }
        }
        /**/
        if (input != null && output != null && input.equals(output)) {
            error(step, "output variable " + output.getName() + " cannot be the same as input variable");
        }
        /**/
    }

    private boolean isPreviousOutput(UserRoutineVariable input, int number) {
        for (UserRoutineStep step : _steps.values()) {
            if (step.getNumber() < number && input.equals(step.getOutput())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Método para establecer código, nombre y descripción de la rutina.
     */
    protected void settleAttributes() {
        _defaultName = StrUtils.getWordyString(_simple);
        _defaultCode = "/" + _defaultName.replace(' ', '/');
    }

    /**
     * Método para agregar variables en clases concretas, ejecutando el método addVariable para cada variable de la rutina.
     */
    protected void settleVariables() {
        logger.trace("add variables to " + _simple);
    }

    /**
     * Método para agregar pasos en clases concretas, ejecutando el método addStep para cada paso de la rutina.
     */
    protected void settleSteps() {
        logger.trace("add steps to " + _simple);
    }

    protected UserRoutineVariable addVariable(Class<? extends Entity> entityClass, String name) {
        name = StringUtils.trimToNull(name);
        UserRoutineVariable variable = new UserRoutineVariable(this, entityClass, name);
        if (!badVariable(entityClass, name)) {
            variable.setEntity(_project.getEntity(entityClass));
            _variables.put(name, variable);
        }
        return variable;
    }

    private boolean badVariable(Class<? extends Entity> entityClass, String name) {
        final String tag = "variable";
        boolean bad = badEntityClass(entityClass, tag);
        bad |= badName(name, tag, _variables);
        return bad;
    }

    protected UserRoutineStep addStep(Class<? extends Entity> entityClass) {
        int number = 10 * (1 + _steps.size());
        UserRoutineStep step = new UserRoutineStep(this, entityClass, number);
        if (!badStep(entityClass)) {
            step.setEntity(_project.getEntity(entityClass));
            _steps.put(number, step);
        }
        return step;
    }

    private boolean badStep(Class<? extends Entity> entityClass) {
        final String tag = "step";
        return badEntityClass(entityClass, tag);
    }

    private boolean badEntityClass(Class<? extends Entity> entityClass, String tag) {
        if (entityClass == null) {
            return error(tag + " entity class is null");
        } else {
            String key = entityClass.getSimpleName();
            if (!_project.getEntitiesMap().containsKey(key)) {
                return error("entity class " + key + " does not belong to this project");
            }
        }
        return false;
    }

    private boolean badName(String name, String tag, Map map) {
        if (name == null) {
            return error(tag + " name is null or blank");
        } else if (map.containsKey(name)) {
            return error(tag + " " + name + " was already added to this routine");
        }
        return false;
    }

    private void warn(String message) {
        logger.warn("routine " + _simple + ": " + message);
        Project.increaseParserWarningCount();
    }

    private void warn(UserRoutineVariable variable, String message) {
        logger.warn("routine " + _simple + ", variable \"" + variable.getName() + "\": " + message);
        Project.increaseParserWarningCount();
    }

    private void warn(UserRoutineStep step, String message) {
        logger.warn("routine " + _simple + ", step " + step.getNumber() / 10 + " \"" + step.getName() + "\": " + message);
        Project.increaseParserWarningCount();
    }

    private boolean error(String message) {
        logger.error("routine " + _simple + ": " + message);
        Project.increaseParserErrorCount();
        _invalid = true;
        return true;
    }

    private boolean error(UserRoutineVariable variable, String message) {
        logger.error("routine " + _simple + ", variable \"" + variable.getName() + "\": " + message);
        Project.increaseParserErrorCount();
        _invalid = true;
        return false;
    }

    private boolean error(UserRoutineStep step, String message) {
        logger.error("routine " + _simple + ", step " + step.getNumber() / 10 + " \"" + step.getName() + "\": " + message);
        Project.increaseParserErrorCount();
        _invalid = true;
        return false;
    }

}
