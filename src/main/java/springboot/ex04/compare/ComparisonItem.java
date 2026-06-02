package springboot.ex04.compare;

import java.util.List;

public record ComparisonItem(
    String method,
    List<String> advantages,
    List<String> disadvantages
) {
}

