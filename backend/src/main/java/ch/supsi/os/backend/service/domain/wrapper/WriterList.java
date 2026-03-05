package ch.supsi.os.backend.service.domain.wrapper;

import ch.supsi.os.backend.service.api.ISerializerVisitor;
import ch.supsi.os.backend.service.api.Visitable;
import ch.supsi.os.backend.service.domain.Writer;

import java.util.ArrayList;
import java.util.List;

/**
 * Wrapper class for a list of {@link Writer} objects to enable the use of the Visitor design pattern.
 * <p>
 * This class extends {@link ArrayList} and implements the {@link Visitable} interface, allowing
 * the list of writers to be processed or serialized using an {@link ISerializerVisitor}.
 * </p>
 * <p>
 * This approach is used to apply the Visitor pattern to collections or other objects that require
 * visitor-based operations.
 * </p>
 *
 * <p><b>Authors:</b> Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class WriterList extends ArrayList<Writer> implements Visitable {

    /**
     * Constructs a {@link WriterList} with the specified list of writers.
     *
     * @param writers the list of {@link Writer} objects to wrap
     */
    public WriterList(List<Writer> writers) {
        super(writers);
    }

    /**
     * Accepts an {@link ISerializerVisitor} to process the list of writers.
     *
     * @param visitor the {@link ISerializerVisitor} to apply
     * @return the result of the visitor's operation as a {@link String}
     */
    @Override
    public String accept(ISerializerVisitor visitor) {
        return visitor.visit(this);
    }
}
