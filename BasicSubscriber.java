package Lab6;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class BasicSubscriber implements Subscriber {

    private final String id;
    private final String name;
    private final Map<String, Object> preferences;

    public BasicSubscriber(String name, Map<String, Object> prefs) {
        this.id = UUID.randomUUID().toString();
        this.name = name;

        this.preferences = new HashMap<>();

        if (prefs != null) {
            for (Map.Entry<String, Object> entry : prefs.entrySet()) {

                if (entry.getValue() instanceof Set) {
                    Set<?> mutableSet = new HashSet<>((Set<?>) entry.getValue());
                    preferences.put(entry.getKey(), mutableSet);
                } else {
                    preferences.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    @Override
    public void notify(News news) {
        System.out.println("[" + name + "] Received: " 
                           + news.getTitle() + " (" 
                           + news.getCategory() + "/" 
                           + news.getSeverity() + ")");
    }

    @Override
    public Map<String, Object> getPreferences() {
        return preferences;
    }

    @Override
    public void updatePreferences(Map<String, Object> newPrefs) {
        for (Map.Entry<String, Object> entry : newPrefs.entrySet()) {
            if (entry.getValue() instanceof Set) {
                preferences.put(entry.getKey(), new HashSet<>((Set<?>) entry.getValue()));
            } else {
                preferences.put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return name; }
}
