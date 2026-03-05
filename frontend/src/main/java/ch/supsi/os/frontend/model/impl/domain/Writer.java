package ch.supsi.os.frontend.model.impl.domain;

/**
 * Represents a writer responsible for specific operations, identified by a key and a description.
 *
 * <p>This class is used to encapsulate information about a writer, including a unique key
 * for identification and a description detailing its purpose or functionality.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
public class Writer {

    private final String key;
    private final String description;

    /**
     * Constructs a {@code Writer} with the specified key and description.
     *
     * @param key a unique identifier for the writer.
     * @param description a brief explanation of the writer's purpose or functionality.
     */
    public Writer(String key, String description) {
        this.key = key;
        this.description = description;
    }

    /**
     * Gets the unique key of the writer.
     *
     * @return the key of the writer.
     */
    public String getKey() {
        return key;
    }

    /**
     * Gets the description of the writer.
     *
     * @return the description of the writer.
     */
    public String getDescription() {
        return description;
    }
}
