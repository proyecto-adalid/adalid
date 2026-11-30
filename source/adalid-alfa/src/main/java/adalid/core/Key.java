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
package adalid.core;

import adalid.core.enums.*;
import adalid.core.interfaces.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class Key extends AbstractArtifact {

    private final List<KeyField> _keyFieldsList = new ArrayList<>();

    private void keyFieldsList_add(KeyField field) { // since 14/01/2025
        appendField(_keyFieldsList, field);
    }

    private boolean _unique;

    private boolean _nullsNotDistinct;

    private boolean _containsNullProperties;

    private boolean _dubiousKeyFieldsWarningEnabled = true;

    @Override
    public String getKeyFeatures(String prefix, String suffix) {
        String unique = isUnique() ? ",UNIQUE" : "";
        if (isNullsNotDistinct()) {
            unique += ",NULLS NOT DISTINCT";
        }
        String fields = keyFieldsFeatures(prefix, suffix);
        return "(Key" + fields + unique + ")";
    }

    private String keyFieldsFeatures(String prefix, String suffix) {
        List<String> list = new ArrayList<>();
        for (KeyField keyField : getKeyFieldsList()) {
            list.add(keyField.getKeyFeatures(prefix, suffix));
        }
        return "[" + StringUtils.join(list, ",") + "]";
    }

    /**
     * @return the key fields
     */
    public List<KeyField> getKeyFieldsList() {
        return _keyFieldsList;
    }

    /**
     * @return the unique indicator
     */
    public boolean isUnique() {
        return _unique;
    }

    /**
     * El método setUnique se utiliza para establecer la unicidad de la clave. Las claves únicas no permiten valores duplicados en las propiedades que
     * las integran.
     *
     * @param unique true, si la clave es única; de lo contrario false
     */
    public void setUnique(boolean unique) {
        _unique = unique;
    }

    public boolean isNullsNotDistinct() {
        return _nullsNotDistinct;
    }

    public boolean isNullsDistinct() {
        return !_nullsNotDistinct;
    }

    /**
     * El método setNullsNotDistinct se utiliza para definir la forma en la que se deben manejar los valores nulos en restricciones e índices únicos.
     * Si el manejador de base de datos de su aplicación es PostgreSQL, de manera predeterminada los valores nulos en una columna única no se
     * consideran iguales, lo que permite múltiples valores nulos en la columna. A partir de la versión 15 de PostgreSQL, setNullsNotDistinct(true)
     * permite modificar esto, haciendo que el índice trate los nulos como iguales. Un índice único de varias columnas solo rechazará los casos en los
     * que todas las columnas indexadas sean iguales en varias filas.
     *
     * @param nullsNotDistinct true, si los valores nulos se deben tratar como iguales; de lo contrario false
     */
    public void setNullsNotDistinct(boolean nullsNotDistinct) {
        _nullsNotDistinct = nullsNotDistinct;
    }

    /**
     * @return the dubious key fields warning enabled indicator
     */
    public boolean isDubiousKeyFieldsWarningEnabled() {
        return _dubiousKeyFieldsWarningEnabled;
    }

    /**
     * el método setDubiousKeyFieldsWarningsEnabled establece si se debe, o no, emitir un mensaje de advertencia cuando la clave tiene campos
     * considerados dudosos. El valor predeterminado del atributo es true.
     *
     * @param enabled true, si se debe emitir un mensaje de advertencia cuando la clave tiene campos considerados dudosos; de lo contrario false
     */
    public void setDubiousKeyFieldsWarningEnabled(boolean enabled) {
        _dubiousKeyFieldsWarningEnabled = enabled;
    }

    /**
     * El método newKeyField se utiliza para agregar propiedades a la clave. Las claves pueden estar integradas por una o más propiedades, y para cada
     * propiedad se puede establecer el orden en el índice correspondiente. La posición relativa de cada propiedad en el índice está determinado por
     * la secuencia en la que se agregan a la clave.
     *
     * @param property propiedad de la entidad; el orden en el índice será ascendente.
     */
    public void newKeyField(Property property) {
        KeyField keyField = new KeyField(this, property);
        keyFieldsList_add(keyField);
    }

    /**
     * El método newKeyField se utiliza para agregar propiedades a la clave. Las claves pueden estar integradas por una o más propiedades, y para cada
     * propiedad se puede establecer el orden en el índice correspondiente. La posición relativa de cada propiedad en el índice está determinado por
     * la secuencia en la que se agregan a la clave.
     *
     * @param property propiedad de la entidad.
     * @param sortOption especifica el orden de la propiedad en el índice. Su valor es uno de los elementos de la enumeración SortOption. Seleccione
     * ASC o DESC para establecer el orden como ascendente o descendente, respectivamente.
     */
    public void newKeyField(Property property, SortOption sortOption) {
        KeyField keyField = new KeyField(this, property, sortOption);
        keyFieldsList_add(keyField);
    }

    /**
     * El método newKeyField se utiliza para agregar propiedades a la clave. Las claves pueden estar integradas por una o más propiedades, y para cada
     * propiedad se puede establecer el orden en el índice correspondiente. La posición relativa de cada propiedad en el índice está determinado por
     * la secuencia en la que se agregan a la clave.
     *
     * @param property una o más propiedades de la entidad; el orden en el índice será ascendente.
     */
    public void newKeyField(Property... property) {
        Property[] properties = property;
        KeyField keyField;
        if (properties != null) {
            for (Property p : properties) {
                keyField = new KeyField(this, p);
                keyFieldsList_add(keyField);
            }
        }
    }

    public boolean isValidKeyFor(PersistentEntity entity) {
        if (_containsNullProperties) {
            return false;
        }
        List<Property> columns = entity.getValidKeyColumnsList(); // revised on 19/04/2025
        List<KeyField> fields = getKeyFieldsList();
        Property property;
        for (KeyField field : fields) {
            property = field.getProperty();
            if (property != null && !property.isCalculable() && columns.contains(property)) {
                continue;
            }
            return false;
        }
        return true;
    }

    public List<String> invalidPropertyNames(PersistentEntity entity) {
        String prefix = entity.getName() + ".";
        List<String> invalidPropertyNames = new ArrayList<>();
        List<Property> invalidProperties = invalidProperties(entity);
        for (Property property : invalidProperties) {
            if (property == null) {
                invalidPropertyNames.add("null");
            } else {
                invalidPropertyNames.add(StringUtils.removeStart(property.getFullName(), prefix));
            }
        }
        return invalidPropertyNames;
    }

    public List<Property> invalidProperties(PersistentEntity entity) {
        List<Property> columns = entity.getValidKeyColumnsList(); // revised on 19/04/2025
        List<KeyField> fields = getKeyFieldsList();
        List<Property> properties = new ArrayList<>();
        Property property;
        for (KeyField field : fields) {
            property = field.getProperty();
            if (property != null && !property.isCalculable() && columns.contains(property)) {
                continue;
            }
            properties.add(property);
        }
        return properties;
    }

    public List<String> dubiousPropertyNames(PersistentEntity entity) {
        String prefix = entity.getName() + ".";
        List<String> dubiousPropertyNames = new ArrayList<>();
        List<Property> dubiousProperties = dubiousProperties(entity);
        for (Property property : dubiousProperties) {
            if (property == null) {
                dubiousPropertyNames.add("null");
            } else {
                dubiousPropertyNames.add(StringUtils.removeStart(property.getFullName(), prefix));
            }
        }
        return dubiousPropertyNames;
    }

    public List<Property> dubiousProperties(PersistentEntity entity) {
        /*
        Oracle 21c Unique Constraints
        https://docs.oracle.com/en/database/oracle/oracle-database/21/sqlrf/constraint.html#GUID-1055EA97-BA6F-4764-A15F-1024FD5B6DFE
        Any row that contains nulls in all key columns satisfies the constraint; hence, any unique key made up of a single column can contain nulls.
        Two rows that contain nulls for one or more key columns and the same combination of values for the other key columns violate the constraint.
        /**/
        List<Property> columns = entity.getValidKeyColumnsList(); // revised on 19/04/2025
        List<KeyField> fields = getKeyFieldsList();
        List<Property> properties = new ArrayList<>();
        Property property;
        for (KeyField field : fields) {
            property = field.getProperty();
            if (property != null && !property.isCalculable() && columns.contains(property)) {
                if (_unique && property.isNullable()) {
                    properties.add(property);
                }
            }
        }
        return properties;
    }

    public boolean isUniqueKeyWithNullProperties() {
        if (_unique) {
            for (KeyField field : getKeyFieldsList()) {
                if (field.getProperty() != null && field.getProperty().isNullable()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCompositeUniqueKeyWithNullProperties() {
        return isMultiProperty() && isUniqueKeyWithNullProperties();
    }

    public boolean isCompositeUniqueKeyWithNullPropertiesAndNullsDistinct() {
        return isNullsDistinct() && isCompositeUniqueKeyWithNullProperties();
    }

    public boolean isSingleProperty() {
        return _keyFieldsList.size() == 1;
    }

    public boolean isMultiProperty() {
        return _keyFieldsList.size() > 1;
    }

    public Property getTheProperty() {
        return _keyFieldsList.size() == 1 ? _keyFieldsList.get(0).getProperty() : null;
    }

}
