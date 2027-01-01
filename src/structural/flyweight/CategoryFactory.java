package structural.flyweight;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CategoryFactory {
    private static final Map<String,TicketCategory> CACHE = new ConcurrentHashMap<>();

    public static TicketCategory getCategory(String name) {
        return CACHE.computeIfAbsent(name, TicketCategory::new);
    }

}
