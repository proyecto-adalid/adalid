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
package adalid.jee2.help.en;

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
        String bid = b("Settings");
        String str = ""
            + "The page " + bid + " is an special " + i("Processing Console") + " "
            + "that allows the user to perform the following functions:"
            + ul(
                b("Change settings") + ": Change your personal settings, that is, your start page, GUI theme, etc.",
                b("Change password") + ": Change your password to access the application.",
                b("Change/Add passkey") + ": Change or add a passkey that allows passwordless authentication.",
                b("Change 2FA") + ": Change the two-factor authentication (2FA) method.",
                b("Change calendar") + ": Change the calendar you have registered in the application.",
                b("Change e-mail") + ": Change the e-mail account you have registered in the application.",
                b("Change google account e-mail") + ": Change the Google account e-mail you have registered in the application.",
                b("Change phone numbers") + ": Change the phone numbers you have registered in the application.",
                b("Upload portrait") + ": Upload an image file (usually your portrait) "
                + "to display as button image in the " + i("Page Header") + ".",
                b("Crop portrait") + ": Crop the previously loaded image.",
                b("Take portrait") + ": Take a photo (usually your portrait) using your device's camera,"
                + "to display as button image in the " + i("Page Header") + "."
            )
            + a("bookmark-cambiarConfiguracion")
            + h3("Change settings")
            + "Using the function " + b("Change settings") + " the user can modify his personal settings. "
            + "The parameters of this function are:"
            + ul(
                b("start page") + ": specifies the page that opens when the user starts a new session. "
                + "Possible values are:",
                ul(
                    u("Default") + ": opens a page selected by the application. "
                    + "If the user has notifications of pending tasks, it would be the page " + b("Tasks") + "; "
                    + "otherwise page " + b("Start Menu") + ".",
                    u("Menu") + ": opens the page " + b("Start Menu") + ".",
                    u("Favorites") + ": opens the page " + b("Favorites") + ".",
                    u("Tasks") + ": opens the page " + b("Tasks") + ".",
                    u("Menu page") + ": opens the page specified in the parameter " + b("menu page") + ". "
                    + "Usually this would be a generated page that can also be opened from the " + b("Start Menu") + ".",
                    u("Other page") + ": opens the page specified in the parameter " + b("other page") + ". "
                    + "Usually this would be a special (non-generated) page that cannot be opened from the " + b("Start Menu") + ". "
                ),
                b("theme") + ": specifies the theme of the interface. "
                + "A theme is a series of graphic elements that modify the external appearance of the application. "
                + "The list of themes includes at least all the " + i("community") + " themes from the component library (PrimeFaces), "
                + "and might include some " + i("premium") + " themes as well. "
                + "This parameter is only available when the application was generated with the option to allow changing the theme.",
                b("rows per page") + ": specifies the initial number of rows per page in the tabular query and/or registration pages.",
                b("inline help") + ": specifies whether or not the field descriptions should be displayed "
                + "in the detailed query and/or registration pages and in the processing consoles.",
                b("confirm discarding") + ": specifies whether or not to confirm when discarding changes on the registration pages.",
                b("confirm end session") + ": specifies whether or not to confirm the end of the session, "
                + "by clicking the button " + ic("fa fa-sign-out") + " on the toolbar.",
                b("show inspector") + ": specifies whether or not to show the Inspector dialog when opening the page.",
                b("show navigator") + ": specifies whether or not to show the Navigator dialog when opening the page."
            )
            + a("bookmark-cambiarPassword")
            + h3("Change password")
            + "The function " + b("Change password") + " is only available when the application uses the JDBC authentication mechanism, "
            + "which uses the credentials stored in the application's database. "
            + "Such an authentication mechanism is very useful for development and test environments. "
            + "In production environments another authentication mechanism is normally used, such as LDAP."
            + BR + BR
            + "To change your password, "
            + "type your current password in the " + b("password") + " field, "
            + "and then type your new password twice, in the " + b("new password") + " and " + b("password confirmation") + " fields. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar."
            + a("bookmark-cambiarPasskey")
            + h3("Change/Add passkey")
            + "To change or add a passkey that allows passwordless authentication, "
            + "type your current password in the " + b("password") + " field, "
            + "and then  a friendly name to identify this device in the " + b("device name") + " field. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar."
            + a("bookmark-cambiarMetodo2fa")
            + h3("Change 2FA")
            + "To change your two-factor authentication (2FA) method, "
            //"type your current password in the " + b("password") + " field, and then "
            + "select an option in the " + b("2FA method") + " field. "
            + "The possible options are: "
            + b("None") + ", " + b("email") + ", " + b("SMS") + " and " + b("Google Authenticator") + ". "
            + "Depending on the application's configuration, only some of the options will be available. "
            + "In addition, to select " + b("email") + ", the user must have an e-mail account registered in the application; "
            + "for " + b("SMS") + ", a mobile phone number capable of receiving SMS messages registered in the application; "
            + "and for " + b("Google Authenticator") + ", a device on which the Google Authenticator application is installed. "
            + "After choosing the method, tap or click the " + b("Process") + " button on the toolbar. "
            + "Occasionally a proof of presence (user verification) using a passkey will be required; "
            + "on those occasions, if you do not have a passkey you will not be able to execute the operation. "
            + "When selecting Google Authenticator, if the user's account is not yet enrolled in Google Authenticator, "
            + "the application will display a QR code on the screen. "
            + "You must scan that code with Google Authenticator on your device, which enrolls your account using a secret key. "
            + "Then, you must enter the 6-digit code that appears in Google Authenticator to confirm that the enrollment was successful. "
            + "In case it is necessary to cancel a previous enrollment, "
            + "for example, due to the loss of a device that did not have synchronization with your Google Account enabled, "
            + "you must change the authentication method to " + b("None") + ". "
            + "Only after canceling the previous one will you be able to perform a new enrollment. "
            + a("bookmark-cambiarCalendario")
            + h3("Change calendar")
            + "To change the calendar you have registered in the application, tap or click the " + b("Search")
            + " button of the " + b("calendar") + " field to open Google Calendar. "
            + "On the left side, locate the calendar you want to register. "
            + "Hover over the calendar name and tap or click the three-dot menu. "
            + "From the menu, select \"Settings and sharing\". "
            + "In the settings page, scroll down to the section \"Integrate calendar\" and tap or click the \"Customize\" button. "
            + "Select items to display, default view, first day of the week, language, and time zone. "
            + "Copy the code that appears in the \"Embed Code\" box. "
            + "Return to this page and paste the copied code into the " + b("calendar") + " field. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar."
            + a("bookmark-cambiarCorreo")
            + h3("Change e-mail")
            + "To change the e-mail account you have registered in the application, "
            //"type your current password in the " + b("password") + " field, and then "
            + "enter your new e-mail address twice, in the " + b("new e-mail") + " and " + b("e-mail confirmation") + " fields. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar. "
            + "Occasionally a proof of presence (user verification) using a passkey will be required; "
            + "on those occasions, if you do not have a passkey you will not be able to execute the operation. "
            + a("bookmark-cambiarCuentaGoogle")
            + h3("Change google account e-mail")
            + "To change the Google account e-mail you have registered in the application, "
            //"type your current password in the " + b("password") + " field, and then "
            + "enter your new e-mail address twice, in the " + b("new e-mail") + " and " + b("e-mail confirmation") + " fields. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar. "
            + "Occasionally a proof of presence (user verification) using a passkey will be required; "
            + "on those occasions, if you do not have a passkey you will not be able to execute the operation. "
            + a("bookmark-cambiarTelefonos")
            + h3("Change phone numbers")
            + "To change the phone numbers you have registered in the application, "
            //"type your current password in the " + b("password") + " field, and then "
            + "type your phone numbers in the " + b("WhatsApp number") + " and " + b("SMS number") + " fields. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar. "
            + "Occasionally a proof of presence (user verification) using a passkey will be required; "
            + "on those occasions, if you do not have a passkey you will not be able to execute the operation. "
            + a("bookmark-cargarRetrato")
            + h3("Upload portrait")
            + "To change the portrait you have registered in the application, "
            + "first tap or click the button " + b("Select") + "; "
            + "choose a graphic file with a maximum size of 128 KB; then tap or click the " + b("Upload") + " button. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar."
            + a("bookmark-recortarRetrato")
            + h3("Crop portrait")
            + "To crop the portrait you have registered in the application, "
            + "On the left image select the area you wish to crop; then tap or click the " + b("Crop") + " button. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar."
            + a("bookmark-tomarRetrato")
            + h3("Take portrait")
            + "To change the portrait you have registered in the application, "
            + "wait until the camera gets to focus and the image is clear; then tap or click the " + b("Shoot") + " button. "
            + "Finally tap or click the " + b("Process") + " button on the toolbar."
            + "";
        /++/
        return str;
    }
    /**/
}
