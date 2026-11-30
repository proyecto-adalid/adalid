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
package meta.entidad.comun.configuracion.rutinas;

import adalid.core.*;
import adalid.core.annotations.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.reflect.Field;
import meta.entidad.comun.configuracion.basica.Dominio;
import meta.entidad.comun.configuracion.basica.Pagina;
import meta.entidad.comun.configuracion.basica.ext.Funcion;

/**
 * @author Jorge Campins
 */
@EntityClass(independent = Kleenean.FALSE, resourceType = ResourceType.CONFIGURATION, resourceGender = ResourceGender.MASCULINE)
@EntityCodeGen(bws = Kleenean.FALSE, fws = Kleenean.FALSE)
@EntitySelectOperation(enabled = Kleenean.TRUE)
@EntityInsertOperation(enabled = Kleenean.TRUE)
@EntityUpdateOperation(enabled = Kleenean.TRUE)
@EntityDeleteOperation(enabled = Kleenean.TRUE)
@EntityTableView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING, inserts = Kleenean.FALSE, updates = Kleenean.FALSE)
@EntityDetailView(enabled = Kleenean.TRUE, mode = EntityViewMode.WRITING)
@EntityTreeView(enabled = Kleenean.FALSE)
@EntityConsoleView(enabled = Kleenean.FALSE)
public class PasoRutina extends AbstractPersistentEntity {

    // <editor-fold defaultstate="collapsed" desc="class constructors">
    public PasoRutina(Artifact declaringArtifact, Field declaringField) {
        super(declaringArtifact, declaringField);
    }
    // </editor-fold>

    @Override
    protected void addAllocationStrings() {
        super.addAllocationStrings();
        super.addAllocationStrings(
            "rutina.grupo",
            "pagina.tipoPagina",
            "pagina.dominio.claseRecurso",
            "pagina.dominioMaestro.claseRecurso",
            "funcion.tipoFuncion",
            "funcion.dominio",
            "funcion.rango",
            "entrada.rutina",
            "entrada.claseRecurso",
            "salida.rutina",
            "salida.claseRecurso"
        );
    }

    @Override
    protected void settleAttributes() {
        super.settleAttributes();
//      setSchema(ProyectoBase.getEsquemaEntidadesComunes());
        // <editor-fold defaultstate="collapsed" desc="localization of PasoRutina's attributes">
        /**/
        setLocalizedLabel(ENGLISH, "routine step");
        setLocalizedLabel(SPANISH, "paso de rutina");
        setLocalizedShortLabel(ENGLISH, "step");
        setLocalizedShortLabel(SPANISH, "paso");
        setLocalizedCollectionLabel(ENGLISH, "Routine Steps");
        setLocalizedCollectionLabel(SPANISH, "Pasos de Rutina");
        setLocalizedCollectionShortLabel(ENGLISH, "Steps");
        setLocalizedCollectionShortLabel(SPANISH, "Pasos");
        /**/
        setLocalizedDescription(ENGLISH, "Each instance of " + b("Routine Steps") + " represents a "
            + "specific action that the user performs through the application's interface"
            + "");
        setLocalizedDescription(SPANISH, "Cada instancia de " + b("Pasos de Rutina") + " representa una "
            + "acción específica que el usuario ejecuta través de la interfaz de la aplicación"
            + "");
        /**/
        setLocalizedShortDescription(ENGLISH, ""
            + "specific action that the user performs through the application interface"
            + "");
        setLocalizedShortDescription(SPANISH, ""
            + "acción específica que el usuario ejecuta través de la interfaz de la aplicación"
            + "");
        /**/
        // </editor-fold>
    }

    @PrimaryKey
    public LongProperty id;

    @VersionProperty
    public LongProperty version;

    @NameProperty
    @PropertyField(sequence = 200, create = Kleenean.TRUE)
    @StringField(maxLength = 50)
    public StringProperty nombre;

    @DescriptionProperty
    @PropertyField(sequence = 200, create = Kleenean.TRUE)
    @StringField(richTextFormat = Kleenean.TRUE)
    public StringProperty descripcion;

    @ForeignKey(onDelete = OnDeleteAction.CASCADE, onUpdate = OnUpdateAction.CASCADE)
    @ManyToOne(main = Kleenean.TRUE, navigability = Navigability.BIDIRECTIONAL, view = MasterDetailView.TABLE_AND_DETAIL)
    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(sequence = 100)
    public RutinaUsuario rutina;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(sequence = 200, create = Kleenean.TRUE, table = Kleenean.TRUE, required = Kleenean.FALSE)
    @MasterSequence(masterField = "rutina", start = 10, step = 10, nextValueRule = NextValueRule.CEILING)
    public IntegerProperty numero;

    @ColumnField(calculable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(view = MasterDetailView.NONE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, update = Kleenean.TRUE, required = Kleenean.TRUE)
    public Dominio dominio;

    @ColumnField(nullable = Kleenean.FALSE)
//  20171213: remove foreign-key referring to Pagina
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, table = Kleenean.TRUE, required = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME_AND_CHARACTER_KEY)
    public Pagina pagina;

    @ColumnField(nullable = Kleenean.FALSE)
//  20171213: remove foreign-key referring to Funcion
//  @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, table = Kleenean.TRUE, required = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME)
    public Funcion funcion;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "funcion")
    public BooleanProperty sinRestricciones;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "funcion")
    public BooleanProperty retornarAlConfirmar;

    @ColumnField(nullable = Kleenean.FALSE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, anchorType = AnchorType.INLINE, anchor = "funcion")
    public BooleanProperty obligatorio;

    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, table = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME)
    public VariableRutina entrada;

    @ColumnField(nullable = Kleenean.TRUE)
    @ForeignKey(onDelete = OnDeleteAction.NONE, onUpdate = OnUpdateAction.NONE)
    @ManyToOne(navigability = Navigability.UNIDIRECTIONAL, view = MasterDetailView.NONE)
    @PropertyField(sequence = 100, create = Kleenean.TRUE, table = Kleenean.TRUE, hiddenWhenNull = Kleenean.TRUE)
    @EntityReferenceSearch(searchType = SearchType.LIST, listStyle = ListStyle.NAME, displayMode = DisplayMode.WRITING, returnUponCommit = Kleenean.TRUE)
    public VariableRutina salida;

    @Override
    protected void settleProperties() {
        super.settleProperties();
        /**/
        nombre.setDefaultValue(funcion.nombreFuncion);
        nombre.setInitialValue(funcion.nombreFuncion);
        /**/
        descripcion.setDefaultValue(funcion.descripcionFuncion);
        descripcion.setInitialValue(funcion.descripcionFuncion);
        /**/
        numero.setMinValue(0);
        numero.setMaxValue(10000);
        /**/
        dominio.setCalculableValueEntityReference(pagina.dominio);
        /**/
        sinRestricciones.setDefaultValue(false);
        sinRestricciones.setInitialValue(false);
        /**/
        BooleanExpression upsert = funcion.tipoFuncion.isIn(funcion.tipoFuncion.CREACION, funcion.tipoFuncion.MODIFICACION);
        retornarAlConfirmar.setDefaultValue(upsert);
        retornarAlConfirmar.setInitialValue(upsert);
        /**/
        obligatorio.setDefaultValue(false);
        obligatorio.setInitialValue(false);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of PasoRutina's properties">
        /**/
        nombre.setLocalizedLabel(ENGLISH, "step name");
        nombre.setLocalizedLabel(SPANISH, "nombre del paso");
        nombre.setLocalizedShortLabel(ENGLISH, "name");
        nombre.setLocalizedShortLabel(SPANISH, "nombre");
        /**/
        descripcion.setLocalizedLabel(ENGLISH, "step description");
        descripcion.setLocalizedLabel(SPANISH, "descripción del paso");
        descripcion.setLocalizedShortLabel(ENGLISH, "description");
        descripcion.setLocalizedShortLabel(SPANISH, "descripción");
        /**/
        numero.setLocalizedLabel(ENGLISH, "step number");
        numero.setLocalizedLabel(SPANISH, "número del paso");
        numero.setLocalizedShortLabel(ENGLISH, "number");
        numero.setLocalizedShortLabel(SPANISH, "número");
        /**/
        funcion.setLocalizedAnchoredLabel(ENGLISH, "name");
        funcion.setLocalizedAnchoredLabel(SPANISH, "nombre");
        /**/
        sinRestricciones.setLocalizedLabel(ENGLISH, "unrestricted");
        sinRestricciones.setLocalizedLabel(SPANISH, "sin restricciones");
        /**/
        retornarAlConfirmar.setLocalizedLabel(ENGLISH, "return upon commit");
        retornarAlConfirmar.setLocalizedLabel(SPANISH, "retorno al confirmar");
        /**/
        obligatorio.setLocalizedLabel(ENGLISH, "mandatory");
        obligatorio.setLocalizedLabel(SPANISH, "obligatorio");
        /**/
        entrada.setLocalizedLabel(ENGLISH, "input variable");
        entrada.setLocalizedLabel(SPANISH, "variable de entrada");
        entrada.setLocalizedShortLabel(ENGLISH, "input");
        entrada.setLocalizedShortLabel(SPANISH, "entrada");
        entrada.setLocalizedDescription(ENGLISH, "variable that stores the instance for which the step should be executed"
            + "; its class must match that of the page's domain or master domain."
            + ", depending on whether it is an instance operation or a Master/Detail page, respectively");
        entrada.setLocalizedDescription(SPANISH, "variable que almacena la instancia para la que se debe ejecutar el paso"
            + "; su clase debe coincidir con la del dominio o dominio maestro de la página"
            + ", dependiendo de si se trata de una operación de instancia o una página Maestro/Detalle, respectivamente");
        /**/
        salida.setLocalizedLabel(ENGLISH, "output variable");
        salida.setLocalizedLabel(SPANISH, "variable de salida");
        salida.setLocalizedShortLabel(ENGLISH, "output");
        salida.setLocalizedShortLabel(SPANISH, "salida");
        salida.setLocalizedDescription(ENGLISH, "variable where the result of the step execution is stored");
        salida.setLocalizedDescription(SPANISH, "variable donde se almacena el resultado de la ejecución del paso");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleLinks() {
        super.settleLinks();
        linkForeignSegmentProperty(rutina.grupo);
    }

    protected Key uk_paso_rutina_0001;

    @Override
    protected void settleKeys() {
        super.settleKeys();
        /**/
        uk_paso_rutina_0001.setUnique(true);
        uk_paso_rutina_0001.newKeyField(rutina, numero, id);
        /**/
        setOrderBy(uk_paso_rutina_0001);
        /**/
    }

    BooleanExpression assert1021, assert1022, assert1023, assert1024;

    BooleanExpression assert1031, assert1032, assert1033, assert1034;

    BooleanExpression assert1041, assert1042, assert1043, assert1044;

    Check check1011;

    Check check1021, check1022, check1023;

    Check check1031, check1032, check1033, check1034;

    Check check1041, check1042, check1043, check1044;

    @Override
    protected void settleExpressions() {
        super.settleExpressions();
        /**/
        assert1021 = pagina.tipoPagina.isEqualTo(pagina.tipoPagina.COMANDO).implies(
            not(funcion.esProgramatica).and(funcion.tipoFuncion.isIn(funcion.tipoFuncion.ARCHIVO, funcion.tipoFuncion.INFORME, funcion.tipoFuncion.PROCESO))
        );
        assert1022 = pagina.tipoPagina.isEqualTo(pagina.tipoPagina.CONSULTA_TABLA).implies(
            funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.CONSULTA)
        );
        assert1023 = pagina.tipoPagina.isEqualTo(pagina.tipoPagina.TABLA).implies(
            funcion.tipoFuncion.isIn(funcion.tipoFuncion.CONSULTA, funcion.tipoFuncion.CREACION)
        );
        assert1024 = pagina.tipoPagina.isEqualTo(pagina.tipoPagina.DETALLE).implies(
            funcion.tipoFuncion.isIn(funcion.tipoFuncion.CREACION, funcion.tipoFuncion.MODIFICACION)
        );
        /**/
        assert1031 = pagina.dominioMaestro.isNotNull().or(funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.MODIFICACION));
        assert1032 = pagina.dominioMaestro.isNotNull().or(funcion.esMetodoInstancia);
        assert1033 = entrada.rutina.isEqualTo(rutina); // y debe ser una variable establecida por un paso anterior de la misma rutina
        assert1034 = funcion.esMetodoInstancia.then(entrada.claseRecurso.isEqualTo(pagina.dominio.claseRecurso))
            .otherwise(entrada.claseRecurso.isEqualTo(pagina.dominioMaestro.claseRecurso));
        /**/
        assert1041 = funcion.esConstructor.or(funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.CONSULTA));
        assert1042 = salida.rutina.isEqualTo(rutina);
        assert1043 = salida.claseRecurso.isEqualTo(funcion.rango);
        assert1044 = salida.isNotEqualTo(entrada);
        /**/
        check1011 = pagina.tipoPagina.isIn(
            pagina.tipoPagina.COMANDO,
            pagina.tipoPagina.TABLA, pagina.tipoPagina.CONSULTA_TABLA,
            pagina.tipoPagina.DETALLE
        );
        /**/
        check1021 = funcion.dominio.isEqualTo(pagina.dominio);
        check1022 = and(assert1021, assert1022, assert1023, assert1024);
        check1023 = funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.MODIFICACION).implies(pagina.dominioMaestro.isNull());
        /**/
        check1031 = assert1031.implies(entrada.isNotNull()); // entrada es requerida
        check1032 = entrada.isNotNull().implies(assert1032); // entrada es permitida
        check1033 = entrada.isNotNull().implies(assert1033);
        check1034 = entrada.isNotNull().implies(assert1034);
        /**/
        check1041 = salida.isNotNull().xnor(assert1041);
        check1042 = salida.isNotNull().implies(assert1042);
        check1043 = salida.isNotNull().implies(assert1043);
        check1044 = salida.isNotNull().and(entrada.isNotNull()).implies(assert1044);
        /**/
        // <editor-fold defaultstate="collapsed" desc="localization of PasoRutina's expressions">
        /**/
        check1011.setLocalizedDescription(ENGLISH, "page type must be Console, Table, Read-only table or Detail");
        check1011.setLocalizedDescription(SPANISH, "tipo de página debe ser Comando, Tabla, Consulta tabla o Detalle");
        check1011.setLocalizedErrorMessage(ENGLISH, "page type is not Console, Table, Read-only table or Detail");
        check1011.setLocalizedErrorMessage(SPANISH, "tipo de página no es Comando, Tabla, Consulta tabla o Detalle");
        /**/
        check1021.setLocalizedDescription(ENGLISH, "function domain must match page domain");
        check1021.setLocalizedDescription(SPANISH, "dominio de la función debe coincidir con el dominio de la página");
        check1021.setLocalizedErrorMessage(ENGLISH, "function domain does not match page domain");
        check1021.setLocalizedErrorMessage(SPANISH, "dominio de la función no coincide con el dominio de la página");
        /**/
        check1022.setLocalizedDescription(ENGLISH, "function must be valid for the page type");
        check1022.setLocalizedDescription(SPANISH, "función debe ser válida para el tipo de página");
        check1022.setLocalizedErrorMessage(ENGLISH, "function is not valid for the page type");
        check1022.setLocalizedErrorMessage(SPANISH, "función no es válida para el tipo de página");
        /**/
        check1023.setLocalizedDescription(ENGLISH, "update operations are not allowed on a Master/Detail view");
        check1023.setLocalizedDescription(SPANISH, "no se permite realizar operaciones de modificación en una vista Maestro/Detalle");
        check1023.setLocalizedErrorMessage(ENGLISH, "update operations are not allowed on a Master/Detail view");
        check1023.setLocalizedErrorMessage(SPANISH, "no se permite realizar operaciones de modificación en una vista Maestro/Detalle");
        /**/
        check1031.setLocalizedDescription(ENGLISH, "input variable must be specified if the page is Master/Detail or the function is Update");
        check1031.setLocalizedDescription(SPANISH, "variable de entrada debe especificarse si la página es Maestro/Detalle o la función es Modificación");
        check1031.setLocalizedErrorMessage(ENGLISH, "input variable must be specified if the page is Master/Detail or the function is Update");
        check1031.setLocalizedErrorMessage(SPANISH, "variable de entrada debe especificarse si la página es Maestro/Detalle o la función es Modificación");
        /**/
        check1032.setLocalizedDescription(ENGLISH, "input variable can be specified if the page is Master/Detail or the function is an instance method");
        check1032.setLocalizedDescription(SPANISH, "variable de entrada puede especificarse si la página es Maestro/Detalle o la función es un método de instancia");
        check1032.setLocalizedErrorMessage(ENGLISH, "input variable can be specified if the page is Master/Detail or the function is an instance method");
        check1032.setLocalizedErrorMessage(SPANISH, "variable de entrada puede especificarse si la página es Maestro/Detalle o la función es un método de instancia");
        /**/
        check1033.setLocalizedDescription(ENGLISH, "input variable must be a variable of the same routine");
        check1033.setLocalizedDescription(SPANISH, "variable de entrada debe ser una variable de la misma rutina");
        check1033.setLocalizedErrorMessage(ENGLISH, "input variable is not a variable of the same routine");
        check1033.setLocalizedErrorMessage(SPANISH, "variable de entrada no es una variable de la misma rutina");
        /**/
        check1034.setLocalizedDescription(ENGLISH, "input variable resource class must match that of the page's domain or master domain");
        check1034.setLocalizedDescription(SPANISH, "clase de recurso de la variable de entrada debe coincidir con la del dominio o dominio maestro de la página");
        check1034.setLocalizedErrorMessage(ENGLISH, "input variable resource class does not match that of the page's domain or master domain");
        check1034.setLocalizedErrorMessage(SPANISH, "clase de recurso de la variable de entrada no coincide con la del dominio o dominio maestro de la página");
        /**/
        check1041.setLocalizedDescription(ENGLISH, "output variable must be specified if and only if the function is a constructor or a query");
        check1041.setLocalizedDescription(SPANISH, "variable de salida debe especificarse si y solo si la función es un constructor o una consulta");
        check1041.setLocalizedErrorMessage(ENGLISH, "output variable must be specified if and only if the function is a constructor or a query");
        check1041.setLocalizedErrorMessage(SPANISH, "variable de salida debe especificarse si y solo si la función es un constructor o una consulta");
        /**/
        check1042.setLocalizedDescription(ENGLISH, "output variable must be a variable of the same routine");
        check1042.setLocalizedDescription(SPANISH, "variable de salida debe ser una variable de la misma rutina");
        check1042.setLocalizedErrorMessage(ENGLISH, "output variable is not a variable of the same routine");
        check1042.setLocalizedErrorMessage(SPANISH, "variable de salida no es una variable de la misma rutina");
        /**/
        check1043.setLocalizedDescription(ENGLISH, "output variable resource class must match function range");
        check1043.setLocalizedDescription(SPANISH, "clase de recurso de la variable de salida debe coincidir con el rango de la función");
        check1043.setLocalizedErrorMessage(ENGLISH, "output variable resource class does not match function range");
        check1043.setLocalizedErrorMessage(SPANISH, "clase de recurso de la variable de salida no coincide con el rango de la función");
        /**/
        check1044.setLocalizedDescription(ENGLISH, "output variable cannot be the same as input variable");
        check1044.setLocalizedDescription(SPANISH, "variable de salida no puede ser la misma variable de entrada");
        check1044.setLocalizedErrorMessage(ENGLISH, "output variable cannot be the same as input variable");
        check1044.setLocalizedErrorMessage(SPANISH, "variable de salida no puede ser la misma variable de entrada");
        /**/
        // </editor-fold>
    }

    @Override
    protected void settleFilters() {
        super.settleFilters();
        /**/
        setInsertFilter(rutina.modificable);
        setUpdateFilter(and(not(rutina.especial), not(rutina.inhabilitada), rutina.inactiva));
        setDeleteFilter(and(not(rutina.especial), not(rutina.inhabilitada), rutina.inactiva));
        /**/
        pagina.setSearchQueryFilter(pagina.dominio.isEqualTo(dominio).and(check1011));
        /**/
        funcion.setSearchQueryFilter(and(check1021, check1022, check1023));
        /**/
        BooleanExpression SELECT = funcion.tipoFuncion.isEqualTo(funcion.tipoFuncion.CONSULTA);
        sinRestricciones.setRenderingFilter(SELECT);
        sinRestricciones.setRequiringFilter(SELECT);
        sinRestricciones.setModifyingFilter(SELECT);
        sinRestricciones.setNullifyingFilter(not(SELECT));
        /**/
        BooleanExpression UPSERT = funcion.tipoFuncion.isIn(funcion.tipoFuncion.CREACION, funcion.tipoFuncion.MODIFICACION);
        retornarAlConfirmar.setRenderingFilter(UPSERT);
        retornarAlConfirmar.setRequiringFilter(UPSERT);
        retornarAlConfirmar.setModifyingFilter(UPSERT);
        retornarAlConfirmar.setNullifyingFilter(not(UPSERT));
        /**/
        entrada.setRequiringFilter(assert1031);
        entrada.setModifyingFilter(assert1032);
        entrada.setNullifyingFilter(not(assert1032));
        entrada.setSearchQueryFilter(assert1033.and(assert1034));
        /**/
        salida.setRequiringFilter(assert1041);
        salida.setModifyingFilter(assert1041);
        salida.setNullifyingFilter(not(assert1041));
        salida.setSearchQueryFilter(assert1042.and(assert1043));
        salida.addSearchValueFilterProperty(salida.rutina, rutina);
        salida.addSearchValueFilterProperty(salida.claseRecurso, funcion.rango);
        /**/
    }

}
