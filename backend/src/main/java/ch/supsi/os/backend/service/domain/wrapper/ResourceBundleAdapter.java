package ch.supsi.os.backend.service.domain.wrapper;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;

import java.util.ResourceBundle;

/**
 * Wrapper class for {@link ResourceBundle} to enable the use of the Visitor design pattern.
 * <p>
 * This class implements the {@link Visitable} interface, allowing a {@link ResourceBundle} object
 * to be serialized or processed using an {@link ISerializerVisitor}.
 * </p>
 * <p>
 * This approach is used to apply the Visitor pattern to classes that cannot be modified directly.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class ResourceBundleAdapter implements Visitable {

    /**
     * The wrapped {@link ResourceBundle} instance.
     */
    private final ResourceBundle bundle;

    /**
     * Constructs a {@link ResourceBundleAdapter} with the specified {@link ResourceBundle}.
     *
     * @param bundle the {@link ResourceBundle} to wrap
     */
    public ResourceBundleAdapter(ResourceBundle bundle) {
        this.bundle = bundle;
    }

    /**
     * Accepts a {@link ISerializerVisitor} to process the wrapped {@link ResourceBundle}.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     */
    @Override
    public String accept(ISerializerVisitor visitor) {
        return visitor.visit(bundle);
    }
}
