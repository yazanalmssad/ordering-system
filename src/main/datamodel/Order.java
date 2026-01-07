package datamodel;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors; // <--- NEU
import java.util.ArrayList;
import java.util.List;

/**
 * Order Entity.
 */
@Getter
@RequiredArgsConstructor
@Accessors(fluent = true) // <--- WICHTIG: Erzeugt id(), customer(), items() statt getId()...
public class Order {

    private final long id;
    private final Customer customer;
    
    // Liste initialisieren
    private final List<OrderItem> items = new ArrayList<>();

    /**
     * Fluent Interface: gibt 'this' zurück für method chaining
     */
    public Order addItem(Article article, int units) {
        if (article != null && units > 0) {
            this.items.add(new OrderItem(article, units));
        }
        return this;
    }

    public int count() {
        return items.size();
    }

    @Getter
    @RequiredArgsConstructor
    @Accessors(fluent = true) // <--- Auch hier für article() und unitsOrdered()
    public class OrderItem {
        private final Article article;
        private final int unitsOrdered;
    }
}