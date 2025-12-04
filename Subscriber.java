package Lab6;

import java.util.Map;

public interface Subscriber {

    void notify(News news);

    String getId();

    Map<String, Object> getPreferences();

    void updatePreferences(Map<String, Object> newPrefs);

    String getName();
}

