package Lab6;

import java.util.*;
import java.util.concurrent.*;

public class NewsAgency {

    private final ConcurrentHashMap<String, Subscriber> subscribers = new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(10);

    private final Map<String, Integer> severityRank = Map.of(
            "info", 0,
            "minor", 1,
            "major", 2,
            "breaking", 3
    );

    public void subscribe(Subscriber sub) {
        subscribers.put(sub.getId(), sub);
        System.out.println("Subscribed: " + sub.getName());
    }

    public void unsubscribe(String subscriberId) {
        Subscriber removed = subscribers.remove(subscriberId);
        if (removed != null) {
            System.out.println("Unsubscribed: " + removed.getName());
        }
    }

    public void updateSubscription(String subscriberId, Map<String, Object> newPrefs) {
        Subscriber sub = subscribers.get(subscriberId);
        if (sub != null) {
            sub.updatePreferences(newPrefs);
            System.out.println("Updated preferences for " + sub.getName());
        }
    }

    private boolean matchesPreferences(News news, Map<String, Object> prefs) {

        if (prefs == null || prefs.isEmpty())
            return true;

        Set<String> categories = (Set<String>) prefs.get("categories");
        if (categories != null && !categories.contains(news.getCategory()))
            return false;

        String minSeverity = (String) prefs.get("min_severity");
        if (minSeverity != null) {
            if (severityRank.get(news.getSeverity()) < severityRank.get(minSeverity))
                return false;
        }

        return true;
    }

    public void publish(News news) {
        System.out.println("\nPublishing: " + news.getTitle());

        for (Subscriber sub : subscribers.values()) {
            if (matchesPreferences(news, sub.getPreferences())) {
                executor.submit(() -> {
                    try {
                        sub.notify(news);
                    } catch (Exception e) {
                        System.out.println("Failed to notify " + sub.getName());
                    }
                });
            }
        }
    }

    public void shutdown() {
        executor.shutdown();
        System.out.println("NewsAgency shutdown.");
    }
}
