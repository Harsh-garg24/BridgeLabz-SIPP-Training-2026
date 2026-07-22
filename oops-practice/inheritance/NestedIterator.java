import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/** LeetCode 341 - Flatten Nested List Iterator. NestedInteger is supplied by LeetCode. */
public class NestedIterator {
    private final Deque<NestedInteger> stack = new ArrayDeque<>();

    public NestedIterator(List<NestedInteger> nestedList) {
        for (int i = nestedList.size() - 1; i >= 0; i--) stack.push(nestedList.get(i));
    }
    public Integer next() { hasNext(); return stack.pop().getInteger(); }
    public boolean hasNext() {
        while (!stack.isEmpty() && !stack.peek().isInteger()) {
            List<NestedInteger> list = stack.pop().getList();
            for (int i = list.size() - 1; i >= 0; i--) stack.push(list.get(i));
        }
        return !stack.isEmpty();
    }

    interface NestedInteger {
        boolean isInteger();
        Integer getInteger();
        List<NestedInteger> getList();
    }
}
