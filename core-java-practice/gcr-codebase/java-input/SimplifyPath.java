import java.util.ArrayDeque;
import java.util.Deque;

/** LeetCode 71: Simplify Path. */
public class SimplifyPath {
    public static String simplifyPath(String path) {
        Deque<String> directories = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.equals("") || part.equals(".")) {
                continue;
            }
            if (part.equals("..")) {
                if (!directories.isEmpty()) {
                    directories.removeLast();
                }
            } else {
                directories.addLast(part);
            }
        }
        return "/" + String.join("/", directories);
    }
}
