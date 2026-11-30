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
package adalid.jee2.help.es;

import adalid.core.Project;
import adalid.jee2.help.AbstractHelpWriter;

/**
 * @author Jorge Campins
 * @deprecated scheduled for removal in version 7.1.0; use {@link adalid.core.ResourceReader#readHtml} instead.
 */
@Deprecated(since = "7.0", forRemoval = false)
public class Personalizacion extends AbstractHelpWriter {

    public Personalizacion() {
        this(null);
    }

    public Personalizacion(Project project) {
        super(project);
    }

    /* commented out in version 7.0.0; scheduled for removal in version 7.1.0
    @Override
    public String getLegacyText() {
        String bid = b("Personalización");
        String str = ""
            + "La página " + bid + " es una " + i("Consola de Procesamiento") + " especial "
            + "que permite al usuario ejecutar las siguientes funciones:"
            + ul(
                b("Cambiar configuración") + ": Cambiar su configuración personal, es decir, su página de inicio, tema de la interfaz gráfica, etc.",
                b("Cambiar contraseña") + ": Cambiar su contraseña para acceder a la aplicación.",
                b("Cambiar/Agregar passkey") + ": Cambiar o agregar una passkey que permita autenticación sin contraseña.",
                b("Cambiar 2FA") + ": Cambiar el método de autenticación de dos factores (2FA).",
                b("Cambiar calendario") + ": cambiar el calendario que tiene registrado en la aplicación.",
                b("Cambiar correo") + ": Cambiar la cuenta de correo electrónico que tiene registrada en la aplicación.",
                b("Cambiar correo cuenta google") + ": Cambiar la cuenta de correo electrónico de la cuenta Google que tiene registrada en la aplicación.",
                b("Cambiar teléfonos") + ": Cambiar los números telefónicos que tiene registrados en la aplicación.",
                b("Cargar retrato") + ": Cargar un archivo de imagen (usualmente su retrato) "
                + "para mostrar como imagen del botón en el " + i("Encabezado de Página") + ".",
                b("Recortar retrato") + ": Recortar la imagen previamente cargada.",
                b("Tomar retrato") + ": Tomar una fotografía (usualmente su retrato) utilizando la cámara de su dispositivo, "
                + "para mostrar como imagen del botón en el " + i("Encabezado de Página") + "."
            )
            + a("bookmark-cambiarConfiguracion")
            + h3("Cambiar configuración")
            + "Mediante la función " + b("Cambiar configuración") + " el usuario puede modificar su configuración personal. "
            + "Los parámetros de esta función son:"
            + ul(
                b("página de inicio") + ": especifica la página que se abre cuando el usuario inicia una nueva sesión de trabajo. "
                + "Los valores posibles son:",
                ul(
                    u("Predeterminada") + ": abre una página seleccionada por la aplicación. "
                    + "Si el usuario tiene notificaciones de tareas pendientes, sería la página " + b("Consulta de Tareas") + "; "
                    + "de lo contrario, la página " + b("Menú de Inicio") + ".",
                    u("Menú") + ": abre la página " + b("Menú de Inicio") + ".",
                    u("Favoritos") + ": abre la página " + b("Favoritos") + ".",
                    u("Tareas") + ": abre la página " + b("Consulta de Tareas") + ".",
                    u("Página del menú") + ": abre la página que se especifica en el parámetro " + b("página del menú") + ". "
                    + "Por lo general, esta sería una página generada que también se puede abrir desde el " + b("Menú de Inicio") + ".",
                    u("Otra página") + ": abre la página que se especifica en el parámetro " + b("otra página") + ". "
                    + "Por lo general, esta sería una página especial (no generada), que no se puede abrir desde el " + b("Menú de Inicio") + ". "
                ),
                b("tema") + ": especifica el tema de la interfaz. "
                + "Un tema es una serie de elementos gráficos que modifican la apariencia externa de la aplicación. "
                + "La lista de temas incluye al menos todos los temas " + i("comunitarios") + " de la biblioteca de componentes (PrimeFaces), "
                + "y podría incluir también algunos temas " + i("premium") + ". "
                + "Este parámetro solo está disponible cuando la aplicación fue generada con la opción de permitir cambiar el tema.",
                b("filas por página") + ": especifica el número inicial de filas por página en las páginas de consulta y/o registro tabular.",
                b("ayuda en línea") + ": especifica si se deben mostrar, o no, las descripciones de los campos "
                + "en las páginas de consulta y/o registro detallado y en las consolas de procesamiento.",
                b("confirmar al descartar") + ": especifica si se debe confirmar, o no, al descartar los cambios en las páginas de registro.",
                b("confirmar al finalizar la sesión") + ": especifica si se debe confirmar, o no, la finalización de la sesión de trabajo, "
                + "al hacer clic en el botón " + ic("fa fa-sign-out") + " de la " + i("Barra de Botones de Acción") + ".",
                b("mostrar inspector") + ": especifica si se debe mostrar, o no, el diálogo Inspector al abrir la página.",
                b("mostrar navegador") + ": especifica si se debe mostrar, o no, el diálogo Navegador al abrir la página."
            )
            + a("bookmark-cambiarPassword")
            + h3("Cambiar contraseña")
            + "La función " + b("Cambiar contraseña") + " solo está disponible cuando la aplicación usa el mecanismo de autenticación JDBC, "
            + "el cual utiliza las credenciales almacenadas en la base de datos de la aplicación. "
            + "Tal mecanismo de autenticación es muy útil para ambientes de desarrollo y pruebas. "
            + "En ambientes de producción normalmente se utiliza otro mecanismo de autenticación, como LDAP."
            + BR + BR
            + "Para cambiar su contraseña, "
            + "escriba su contraseña actual en el campo " + b("contraseña") + ", "
            + "y luego escriba su nueva contraseña dos veces, en los campos " + b("nueva contraseña") + " y " + b("confirmación de la contraseña") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + "."
            + a("bookmark-cambiarPasskey")
            + h3("Cambiar/Agregar passkey")
            + "Para cambiar o agregar una passkey que permita autenticación sin contraseña, "
            + "escriba su contraseña actual en el campo " + b("contraseña") + ", "
            + "y luego escriba un nombre descriptivo para identificar este dispositivo, en el campo " + b("nombre del dispositivo") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + "."
            + a("bookmark-cambiarMetodo2fa")
            + h3("Cambiar 2FA")
            + "Para cambiar su método de autenticación de dos factores (2FA), "
            //"escriba su contraseña actual en el campo " + b("contraseña") + ", y luego "
            + "seleccione una opción en el campo " + b("método 2FA") + ". "
            + "Las opciones posibles son: "
            + b("Ninguno") + ", " + b("Correo Electrónico") + ", " + b("Mensaje de Texto") + " y " + b("Autenticador de Google") + ". "
            + "Dependiendo de la configuración de la aplicación, solo algunas de las opciones estarán disponibles. "
            + "Además, para seleccionar " + b("Correo Electrónico") + ", el usuario debe tener una cuenta de correo electrónico registrada en la aplicación; "
            + "para " + b("Mensaje de Texto") + ", un número de teléfono móvil. capaz de recibir mensajes SMS, registrado en la aplicación; "
            + "y para " + b("Autenticador de Google") + ", un dispositivo en el cual tenga instalada la aplicación Google Authenticator. "
            + "Después de seleccionar el método, toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + ". "
            + "Ocasionalmente se exigirá una prueba de presencia (verificación de usuario) usando una passkey; "
            + "en esas ocasiones, si no dispone de una passkey no podrá ejecutar la operación. "
            + "Al seleccionar Autenticador de Google, si la cuenta del usuario aún no está inscrita en el Autenticador de Google, "
            + "la aplicación mostrará un código QR en la pantalla. "
            + "Debe escanear ese código con Google Authenticator en su dispositivo, lo que inscribe su cuenta mediante una clave secreta. "
            + "Luego, debe ingresar el código de 6 dígitos que aparece en Google Authenticator para confirmar que la inscripción fue exitosa. "
            + "En caso de que sea necesario anular una inscripción previa, "
            + "por ejemplo, por pérdida de un dispositivo que no tenía la sincronización con su Cuenta de Google activada, "
            + "debe cambiar el método de autenticación a " + b("Ninguno") + ". "
            + "Solo después de anular la anterior podrá realizar una nueva inscripción. "
            + a("bookmark-cambiarCalendario")
            + h3("Cambiar calendario")
            + "Para cambiar el calendario que tiene registrado en la aplicación, clique el botón " + b("Buscar")
            + " del campo " + b("calendario") + " para abrir Google Calendar. "
            + "En el lado izquierdo, ubique el calendario que desea registrar. "
            + "Coloque el puntero sobre el nombre del calendario y clique el menú de tres puntos. "
            + "En el menú, seleccione \"Configuración y uso compartido\". "
            + "En la página de configuración, desplácese hasta la sección \"Integrar calendario\" y clique el botón \"Personalizar\". "
            + "Seleccione los elementos a mostrar, la vista predeterminada, el primer día de la semana, el idioma y la zona horaria. "
            + "Copie el código que aparece en el cuadro \"Incorporar código\". "
            + "Regrese a esta página y pegue el código copiado en el campo " + b("calendario") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + "."
            + a("bookmark-cambiarCorreo")
            + h3("Cambiar correo")
            + "Para cambiar la cuenta de correo electrónico que tiene registrada en la aplicación, "
            //"escriba su contraseña actual en el campo " + b("contraseña") + ", y luego "
            + "escriba su nuevo correo dos veces, en los campos " + b("nuevo correo") + " y " + b("confirmación del correo") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + ". "
            + "Ocasionalmente se exigirá una prueba de presencia (verificación de usuario) usando una passkey; "
            + "en esas ocasiones, si no dispone de una passkey no podrá ejecutar la operación. "
            + a("bookmark-cambiarCuentaGoogle")
            + h3("Cambiar correo cuenta google")
            + "Para cambiar el correo electrónico de la cuenta Google que tiene registrado en la aplicación, "
            //"escriba su contraseña actual en el campo " + b("contraseña") + ", y luego "
            + "escriba su nuevo correo dos veces, en los campos " + b("nuevo correo") + " y " + b("confirmación del correo") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + ". "
            + "Ocasionalmente se exigirá una prueba de presencia (verificación de usuario) usando una passkey; "
            + "en esas ocasiones, si no dispone de una passkey no podrá ejecutar la operación. "
            + a("bookmark-cambiarTelefonos")
            + h3("Cambiar teléfonos")
            + "Para cambiar los números telefónicos que tiene registrados en la aplicación, "
            //"escriba su contraseña actual en el campo " + b("contraseña") + ", y luego "
            + "escriba sus números telefónicos, en los campos " + b("número WhatsApp") + " y " + b("número SMS") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + ". "
            + "Ocasionalmente se exigirá una prueba de presencia (verificación de usuario) usando una passkey; "
            + "en esas ocasiones, si no dispone de una passkey no podrá ejecutar la operación. "
            + a("bookmark-cargarRetrato")
            + h3("Cargar retrato")
            + "Para cambiar el retrato que tiene registrado en la aplicación, "
            + "primero toque o clique el botón " + b("Seleccionar") + "; "
            + "escoja un archivo gráfico con un tamaño máximo de 128 KB; luego toque o clique el botón " + b("Cargar") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + "."
            + a("bookmark-recortarRetrato")
            + h3("Recortar retrato")
            + "Para recortar el retrato que tiene registrado en la aplicación, "
            + "en la imagen izquierda seleccione el área que desea recortar; luego toque o clique el botón " + b("Recortar") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + "."
            + a("bookmark-tomarRetrato")
            + h3("Tomar retrato")
            + "Para cambiar el retrato que tiene registrado en la aplicación, "
            + "espere hasta que la cámara logre enfocar y la imagen se vea nítida; luego toque o clique el botón " + b("Fotografiar") + ". "
            + "Finalmente toque o clique el botón " + b("Procesar") + " de la " + i("Barra de Botones de Acción") + "."
            + "";
        /++/
        return str;
    }
    /**/
}
