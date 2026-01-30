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
package adalid.core.parameters;

import adalid.core.annotations.*;
import adalid.core.data.types.*;
import adalid.core.enums.*;
import adalid.core.interfaces.*;
import adalid.core.properties.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.lang.StringUtils;

/**
 * @author Jorge Campins
 */
public class StringParameter extends StringData implements AlphanumericParameter {

    @Override
    protected List<Class<? extends Annotation>> getValidFieldAnnotations() {
        List<Class<? extends Annotation>> valid = super.getValidFieldAnnotations();
        valid.add(EmbeddedDocument.class);
        valid.add(FileReference.class);
        valid.add(ParameterField.class);
        valid.add(PasswordField.class);
        valid.add(StringField.class);
        valid.add(UniformResourceLocator.class);
        return valid;
    }

    /**
     * @return the file-upload auto-start indicator
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public boolean isFileUploadAutoStart() {
        Boolean fileUploadAutoStart = fileUploadAutoStart();
        if (fileUploadAutoStart == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.isFileUploadAutoStart();
            }
        }
        return super.isFileUploadAutoStart();
    }

    /**
     * @return the file-upload auto-process indicator
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public boolean isFileUploadAutoProcess() {
        Boolean fileUploadAutoProcess = fileUploadAutoProcess();
        if (fileUploadAutoProcess == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.isFileUploadAutoProcess();
            }
        }
        return super.isFileUploadAutoProcess();
    }

    /**
     * @return the file-upload virus-scan indicator
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public boolean isFileUploadVirusScan() {
        Boolean fileUploadVirusScan = fileUploadVirusScan();
        if (fileUploadVirusScan == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.isFileUploadVirusScan();
            }
        }
        return super.isFileUploadVirusScan();
    }

    /**
     * @return the file-upload file limit
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public int getFileUploadFileLimit() {
        int fileUploadFileLimit = fileUploadFileLimit();
        if (fileUploadFileLimit < 0) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getFileUploadFileLimit();
            }
        }
        return super.getFileUploadFileLimit();
    }

    /**
     * @return the file-upload file limit
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public int getFileUploadUndoLimit() {
        int fileUploadUndoLimit = fileUploadUndoLimit();
        if (fileUploadUndoLimit < 0) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getFileUploadUndoLimit();
            }
        }
        return super.getFileUploadUndoLimit();
    }

    /**
     * @return the max input file size
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public int getMaxInputFileSize() {
        int maxInputFileSize = maxInputFileSize();
        if (maxInputFileSize < 0) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getMaxInputFileSize();
            }
        }
        return super.getMaxInputFileSize();
    }

    /**
     * @return the valid input file types
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public MimeType[] getValidInputFileTypes() {
        MimeType[] validInputFileTypes = super.getValidInputFileTypes();
        if (validInputFileTypes == null || validInputFileTypes.length == 0) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getValidInputFileTypes();
            }
        }
        return validInputFileTypes;
    }

    /**
     * @return the valid input file pattern
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Pattern getValidInputFilePattern() {
        Pattern validInputFilePattern = super.getValidInputFilePattern();
        if (validInputFilePattern == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getValidInputFilePattern();
            }
        }
        return validInputFilePattern;
    }

    /**
     * @return the upload storage option
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public UploadStorageOption getUploadStorageOption() {
        UploadStorageOption uploadStorageOption = super.getUploadStorageOption();
        if (uploadStorageOption == null || uploadStorageOption.equals(UploadStorageOption.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getUploadStorageOption();
            }
        }
        return uploadStorageOption;
    }

    /**
     * @return the blob field name
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public String getPathTemplate() {
        String pathTemplate = super.getPathTemplate();
        if (StringUtils.isBlank(pathTemplate)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getPathTemplate();
            }
        }
        return pathTemplate;
    }

    /**
     * @return the blob field name
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public String getBlobFieldName() {
        String blobFieldName = super.getBlobFieldName();
        if (StringUtils.isBlank(blobFieldName)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getBlobFieldName();
            }
        }
        return blobFieldName;
    }

    /**
     * @return the blob field
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Field getBlobField() {
        Field blobField = super.getBlobField();
        if (blobField == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getBlobField();
            }
        }
        return blobField;
    }

    /**
     * @return the blob property
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Property getBlobProperty() {
        Property blobProperty = super.getBlobProperty();
        if (blobProperty == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getBlobProperty();
            }
        }
        return blobProperty;
    }

    /**
     * @return the join field name
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public String getJoinFieldName() {
        String joinFieldName = super.getJoinFieldName();
        if (StringUtils.isBlank(joinFieldName)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getJoinFieldName();
            }
        }
        return joinFieldName;
    }

    /**
     * @return the join field
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Field getJoinField() {
        Field joinField = super.getJoinField();
        if (joinField == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getJoinField();
            }
        }
        return joinField;
    }

    /**
     * @return the join property
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Property getJoinProperty() {
        Property joinProperty = super.getJoinProperty();
        if (joinProperty == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getJoinProperty();
            }
        }
        return joinProperty;
    }

    /**
     * @return the load field name
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public String getLoadFieldName() {
        String loadFieldName = super.getLoadFieldName();
        if (StringUtils.isBlank(loadFieldName)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getLoadFieldName();
            }
        }
        return loadFieldName;
    }

    /**
     * @return the load field
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Field getLoadField() {
        Field loadField = super.getLoadField();
        if (loadField == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getLoadField();
            }
        }
        return loadField;
    }

    /**
     * @return the load property
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Property getLoadProperty() {
        Property loadProperty = super.getLoadProperty();
        if (loadProperty == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getLoadProperty();
            }
        }
        return loadProperty;
    }

    /**
     * @return the text field name
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public String getTextFieldName() {
        String textFieldName = super.getTextFieldName();
        if (StringUtils.isBlank(textFieldName)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getTextFieldName();
            }
        }
        return textFieldName;
    }

    /**
     * @return the text field
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Field getTextField() {
        Field textField = super.getTextField();
        if (textField == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getTextField();
            }
        }
        return textField;
    }

    /**
     * @return the text property
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Property getTextProperty() {
        Property textProperty = super.getTextProperty();
        if (textProperty == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getTextProperty();
            }
        }
        return textProperty;
    }

    /**
     * @return the updateable file reference option
     */
    @Override // Implements method from: FileReference (StringProperty/StringParameter)
    public Kleenean getUpdateableFileReference() {
        Kleenean updateableFileReference = super.getUpdateableFileReference();
        if (updateableFileReference == null || updateableFileReference.equals(Kleenean.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getUpdateableFileReference();
            }
        }
        return updateableFileReference;
    }

    /**
     * @return the url type
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public UrlType getUrlType() {
        UrlType urlType = super.getUrlType();
        if (urlType == null || urlType.equals(UrlType.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getUrlType();
            }
        }
        return urlType;
    }

    /**
     * @return the url display mode
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public DisplayMode getUrlDisplayMode() {
        DisplayMode displayMode = super.getUrlDisplayMode();
        if (displayMode == null || displayMode.equals(DisplayMode.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getUrlDisplayMode();
            }
        }
        return displayMode;
    }

    /**
     * @return the url display type
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public UrlDisplayType getUrlDisplayType() {
        UrlDisplayType displayType = super.getUrlDisplayType();
        if (displayType == null || displayType.equals(UrlDisplayType.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getUrlDisplayType();
            }
        }
        return displayType;
    }

    /**
     * @return the source URLs
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public String[] getSourceURLs() {
        String[] sourceURLs = super.getSourceURLs();
        if (sourceURLs == null || sourceURLs.length == 0) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getSourceURLs();
            }
        }
        return sourceURLs;
    }

    /**
     * @return the search URL
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public String getSearchURL() {
        String searchURL = super.getSearchURL();
        if (StringUtils.isBlank(searchURL)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getSearchURL();
            }
        }
        return searchURL;
    }

    /**
     * @return the validation pattern
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public Pattern getPattern() {
        Pattern pattern = super.getPattern();
        if (pattern == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getPattern();
            }
        }
        return pattern;
    }

    /**
     * @return the encoding enabled indicator
     */
    @Override // Implements method from: UniformResourceLocator (StringProperty/StringParameter)
    public boolean isEncodingEnabled() {
        Boolean encodingEnabled = encodingEnabled();
        if (encodingEnabled == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.isEncodingEnabled();
            }
        }
        return super.isEncodingEnabled();
    }

    /**
     * @return the embedded document type
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public EmbeddedDocumentType getEmbeddedDocumentType() {
        EmbeddedDocumentType embeddedDocumentType = super.getEmbeddedDocumentType();
        if (embeddedDocumentType == null || embeddedDocumentType.equals(EmbeddedDocumentType.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getEmbeddedDocumentType();
            }
        }
        return embeddedDocumentType;
    }

    /**
     * @return the embedded document style
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public EmbeddedDocumentStyle getEmbeddedDocumentStyle() {
        EmbeddedDocumentStyle embeddedDocumentStyle = super.getEmbeddedDocumentStyle();
        if (embeddedDocumentStyle == null || embeddedDocumentStyle.equals(EmbeddedDocumentStyle.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getEmbeddedDocumentStyle();
            }
        }
        return embeddedDocumentStyle;
    }

    /**
     * @return the large display width
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int getLargeDisplayWidth() {
        int largeWidth = super.getLargeDisplayWidth();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getLargeDisplayWidth();
            }
        }
        return largeWidth;
    }

    /**
     * @return the large display height
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int getLargeDisplayHeight() {
        int largeHeight = super.getLargeDisplayHeight();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getLargeDisplayHeight();
            }
        }
        return largeHeight;
    }

    /**
     * @return the medium display width
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int getMediumDisplayWidth() {
        int mediumWidth = super.getMediumDisplayWidth();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getMediumDisplayWidth();
            }
        }
        return mediumWidth;
    }

    /**
     * @return the medium display height
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int getMediumDisplayHeight() {
        int mediumHeight = super.getMediumDisplayHeight();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getMediumDisplayHeight();
            }
        }
        return mediumHeight;
    }

    /**
     * @return the small display width
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int getSmallDisplayWidth() {
        int smallWidth = super.getSmallDisplayWidth();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getSmallDisplayWidth();
            }
        }
        return smallWidth;
    }

    /**
     * @return the small display height
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int getSmallDisplayHeight() {
        int smallHeight = super.getSmallDisplayHeight();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getSmallDisplayHeight();
            }
        }
        return smallHeight;
    }

    /**
     * @return the display width array [large, medium, small]
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int[] getDisplayWidth() {
        int[] displayWidth = super.getDisplayWidth();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getDisplayWidth();
            }
        }
        return displayWidth;
    }

    /**
     * @return the display height array [large, medium, small]
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public int[] getDisplayHeight() {
        int[] displayHeight = super.getDisplayHeight();
        if (isUndefinedDisplaySize()) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getDisplayHeight();
            }
        }
        return displayHeight;
    }

    /**
     * @return the resizable indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public boolean isResizable() {
        Boolean resizable = resizable();
        if (resizable == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.isResizable();
            }
        }
        return super.isResizable();
    }

    /**
     * @return the frame border indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getFrameBorder() {
        Boolean frameBorder = super.getFrameBorder();
        if (frameBorder == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getFrameBorder();
            }
        }
        return frameBorder;
    }

    /**
     * @return the encrypted media indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getEncryptedMedia() {
        Boolean encryptedMedia = super.getEncryptedMedia();
        if (encryptedMedia == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getEncryptedMedia();
            }
        }
        return encryptedMedia;
    }

    /**
     * @return the accelerometer indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getAccelerometer() {
        Boolean accelerometer = super.getAccelerometer();
        if (accelerometer == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getAccelerometer();
            }
        }
        return accelerometer;
    }

    /**
     * @return the autoplay indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getAutoplay() {
        Boolean autoplay = super.getAutoplay();
        if (autoplay == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getAutoplay();
            }
        }
        return autoplay;
    }

    /**
     * @return the gyroscope indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getGyroscope() {
        Boolean gyroscope = super.getGyroscope();
        if (gyroscope == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getGyroscope();
            }
        }
        return gyroscope;
    }

    /**
     * @return the picture-in-picture indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getPictureInPicture() {
        Boolean pictureInPicture = super.getPictureInPicture();
        if (pictureInPicture == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getPictureInPicture();
            }
        }
        return pictureInPicture;
    }

    /**
     * @return the full screen indicator
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public Boolean getFullScreen() {
        Boolean fullScreen = super.getFullScreen();
        if (fullScreen == null) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getFullScreen();
            }
        }
        return fullScreen;
    }

    /**
     * @return the embedded document loading
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public EmbeddedDocumentLoading getLoading() {
        EmbeddedDocumentLoading loading = super.getLoading();
        if (loading == null || loading.equals(EmbeddedDocumentLoading.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getLoading();
            }
        }
        return loading;
    }

    /**
     * @return the referrer policy
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public EmbeddedDocumentPolicy getReferrerPolicy() {
        EmbeddedDocumentPolicy referrerPolicy = super.getReferrerPolicy();
        if (referrerPolicy == null || referrerPolicy.equals(EmbeddedDocumentPolicy.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getReferrerPolicy();
            }
        }
        return referrerPolicy;
    }

    /**
     * @return the sandbox mode
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public EmbeddedDocumentSandbox getSandbox() {
        EmbeddedDocumentSandbox sandbox = super.getSandbox();
        if (sandbox == null || sandbox.equals(EmbeddedDocumentSandbox.UNSPECIFIED)) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getSandbox();
            }
        }
        return sandbox;
    }

    /**
     * @return the embedded document URLs embeddedDocument
     */
    @Override // Implements method from: EmbeddedDocument (StringProperty/StringParameter)
    public String[] getEmbeddedDocumentURLs() {
        String[] embeddedDocumentURLs = super.getEmbeddedDocumentURLs();
        if (embeddedDocumentURLs == null || embeddedDocumentURLs.length == 0) {
            StringProperty linkedProperty = getParameterLinkedProperty();
            if (linkedProperty != null) {
                return linkedProperty.getEmbeddedDocumentURLs();
            }
        }
        return embeddedDocumentURLs;
    }

    private StringProperty getParameterLinkedProperty() {
        return getLinkedProperty() instanceof StringProperty linkedProperty ? linkedProperty : null;
    }

}
