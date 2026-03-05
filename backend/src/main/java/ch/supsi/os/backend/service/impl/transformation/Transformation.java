package ch.supsi.os.backend.service.impl.transformation;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;
import ch.supsi.os.backend.service.exception.ServiceException;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Abstract base class for all image transformations.
 * <p>
 * This class provides common properties and methods for image transformations,
 * and supports polymorphic serialization/deserialization using Jackson.
 * It implements both {@link TransformationStrategy} for executing transformations
 * and {@link Visitable} for serialization via the Visitor design pattern.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "@class"
)
public abstract class Transformation implements TransformationStrategy, Visitable {

    /**
     * The translation key used to identify the transformation.
     */
    private String translationKey;

    /**
     * The type of the transformation (e.g., "rotate", "flip").
     */
    private String type;

    /**
     * The fully qualified class path for the transformation's implementation.
     */
    private String classPath;

    /**
     * Default constructor for {@link Transformation}.
     */
    public Transformation() {}

    /**
     * Constructs a {@link Transformation} with the specified properties.
     *
     * @param translationKey the translation key for the transformation
     * @param type           the type of the transformation
     * @param classPath      the class path for the transformation implementation
     */
    public Transformation(String translationKey, String type, String classPath) {
        this.translationKey = translationKey;
        this.type = type;
        this.classPath = classPath;
    }

    /**
     * Retrieves the type of the transformation.
     *
     * @return the transformation type
     */
    public String getType() {
        return type;
    }

    /**
     * Retrieves the class path for the transformation implementation.
     *
     * @return the class path
     */
    public String getClassPath() {
        return classPath;
    }

    /**
     * Accepts an {@link ISerializerVisitor} to process or serialize the {@link Transformation}.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     * @throws ServiceException if an error occurs during serialization
     */
    @Override
    public String accept(ISerializerVisitor visitor) throws ServiceException {
        return visitor.visit(this);
    }

    /**
     * Retrieves the translation key for the transformation.
     * <p>
     * The translation key is used for localization or identifying the transformation
     * in pipelines or user interfaces.
     * </p>
     *
     * @return the translation key as a {@link String}
     */
    public String getTranslationKey() {
        return translationKey;
    };
}
