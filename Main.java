package Lab6;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        NewsAgency agency = new NewsAgency();

        Subscriber alice = new BasicSubscriber(
                "Alice",
                Map.of("categories", Set.of("tech", "business"), "min_severity", "info")
        );

        Subscriber bob = new BasicSubscriber(
                "Bob",
                Map.of("categories", Set.of("politics"), "min_severity", "major")
        );

        Subscriber caitlyn = new BasicSubscriber("Caitlyn", null);

        agency.subscribe(alice);
        agency.subscribe(bob);
        agency.subscribe(caitlyn);

        News n1 = new News(
                "1", "Tech Breakthrough!", "Something big happened.",
                "tech", "breaking", LocalDateTime.now(), "AgencyA"
        );

        agency.publish(n1);

        agency.unsubscribe(bob.getId());

        News n2 = new News(
                "2", "Political Update", "Major political event.",
                "politics", "major", LocalDateTime.now(), "AgencyB"
        );

        agency.publish(n2);

        agency.updateSubscription(alice.getId(), Map.of("categories", Set.of("tech")));

        agency.shutdown();
    }
}
