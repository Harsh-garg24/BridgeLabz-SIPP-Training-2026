import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Extracts and counts email domains from emails.txt. */
public class EmailDomainCounter {
    public static void main(String[] args) {
        try {
            List<String> emails = Files.readAllLines(Path.of("emails.txt"));
            String[] domains = new String[emails.size()];
            Map<String, Integer> counts = new LinkedHashMap<>();

            for (int i = 0; i < emails.size(); i++) {
                String email = emails.get(i).trim();
                int atIndex = email.indexOf('@');
                if (atIndex <= 0 || atIndex == email.length() - 1) {
                    continue;
                }
                domains[i] = email.substring(atIndex + 1);
                counts.put(domains[i], counts.getOrDefault(domains[i], 0) + 1);
            }
            counts.forEach((domain, count) -> System.out.println(domain + ": " + count));
        } catch (IOException exception) {
            System.out.println("Unable to read email file.");
        }
    }
}
