package datamodel;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

@Getter
@RequiredArgsConstructor
@Accessors(fluent = true) // Erzeugt id() und description() automatisch
public class Article {

    private final String id;
    private final String description;
    
    // Intern speichern wir es sauber als camelCase
    private final long unitPrice;
    
    // Standardmäßig false, wird durch den 2. Konstruktor gesetzt
    private final boolean isReducedVAT; 

    // Konstruktor für Standard-Artikel (nur 3 Argumente)
    public Article(String id, String description, long unitPrice) {
        this(id, description, unitPrice, false);
    }

    // --- Brücken-Methoden für RunDatamodelDemo (Snake-Case Kompatibilität) ---

    public long unit_price() {
        return unitPrice;
    }

    public boolean reduced_VAT() {
        return isReducedVAT;
    }
}