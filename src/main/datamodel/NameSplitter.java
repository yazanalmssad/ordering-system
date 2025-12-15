package datamodel;

import java.util.Optional;

/**
 * Interface definition for splitting names.
 */
public interface NameSplitter {

    /**
     * {@link NameSplitter} <i>Singleton</i> instance getter.
     * @return reference to <i>Singleton</i> instance
     */
    static NameSplitter getInstance() {
        // HIER IST DER FIX: Wir rufen jetzt deine echte Implementierung auf!
        return NameSplitterImpl.getInstance();
    }

    /**
     * Record of a name split into {@code name} and {@code firstNames} parts.
     */
    public record SplitName(String name, String firstNames) { }

    /**
     * Split single-String name into last- and first name parts.
     * @param name single-String name to split into first- and last name parts
     * @returns record {@link SplitName} or empty {@link Optional} if name
     * is illegal or could not be split
     */
    public Optional<SplitName> split(String name);

}