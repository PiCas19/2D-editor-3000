package ch.supsi.os.frontend.model.impl.domain;

/**
 * Represents a transformation that can be applied to an image.
 *
 * <p>This class is used to define transformations with a specific type and a translation key
 * for localization purposes. It is commonly utilized in the context of image processing
 * to identify and categorize different operations.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Transformation {

    private String translationKey;
    private String type;

    /**
     * Default constructor for creating an empty {@code Transformation}.
     * Both fields {@code translationKey} and {@code type} will be initialized to {@code null}.
     */
    public Transformation() {}

    /**
     * Constructs a {@code Transformation} with the specified translation key and type.
     *
     * @param translationKey a string key used for localization or identifying the transformation in the UI.
     * @param type a string representing the type or category of the transformation, such as "rotate", "scale", or "filter".
     */
    public Transformation(String translationKey, String type) {
        this.translationKey = translationKey;
        this.type = type;
    }

    /**
     * Gets the translation key of this transformation.
     *
     * @return the translation key, or {@code null} if it has not been set.
     */
    public String getTranslationKey() {
        return translationKey;
    }

    /**
     * Gets the type of this transformation.
     *
     * @return the type, or {@code null} if it has not been set.
     */
    public String getType() {
        return type;
    }

}
