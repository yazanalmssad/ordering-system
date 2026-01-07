package datamodel;

import java.util.Optional;

/**
 * Implementation of the NameSplitter interface using the Singleton pattern.
 */
public class NameSplitterImpl implements NameSplitter {

    // 1. Singleton Instanz
    private static final NameSplitterImpl instance = new NameSplitterImpl();

    // 2. Privater Konstruktor
    private NameSplitterImpl() {
    }

    // 3. Öffentlicher Zugriff
    public static NameSplitterImpl getInstance() {
        return instance;
    }

    @Override
    public Optional<SplitName> split(String name) {
        // Null oder Leer checken
        if (name == null || name.isBlank()) {
            return Optional.empty();
        }

        // Bereinigung: Anführungszeichen entfernen, Trimmen
        String cleanName = name.replaceAll("[\"']", "").trim();
        
        if (cleanName.isEmpty()) {
            return Optional.empty();
        }

        String lastName = "";
        String firstNames = "";

        // STRATEGIE A: Trennzeichen vorhanden (Komma oder Semikolon)
        // Format: "Nachname, Vorname"
        if (cleanName.matches(".*[,;].*")) {
            String[] parts = cleanName.split("[,;]");
            
            // Teil vor dem Komma ist Nachname
            if (parts.length > 0) {
                lastName = parts[0].trim();
            }
            // Teil nach dem Komma ist Vorname
            if (parts.length > 1) {
                firstNames = parts[1].trim();
            }
            
        } 
        // STRATEGIE B: Kein Trennzeichen
        // Format: "Vorname Mittelname Nachname"
        else {
            // Split am Leerzeichen (auch mehrere Leerzeichen)
            String[] parts = cleanName.split("\\s+");
            
            if (parts.length > 0) {
                // Das letzte Wort ist der Nachname
                lastName = parts[parts.length - 1];
                
                // Alles davor zusammenbauen als Vornamen
                if (parts.length > 1) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < parts.length - 1; i++) {
                        sb.append(parts[i]);
                        if (i < parts.length - 2) {
                            sb.append(" ");
                        }
                    }
                    firstNames = sb.toString();
                }
            }
        }

        // Fein-Säuberung: Doppelte Leerzeichen im Ergebnis entfernen
        firstNames = firstNames.replaceAll("\\s+", " ");
        lastName = lastName.replaceAll("\\s+", " ");

        return Optional.of(new SplitName(lastName, firstNames));
    }
}