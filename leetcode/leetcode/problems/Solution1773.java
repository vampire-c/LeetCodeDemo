package leetcode.problems;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution1773 {

    public static void main(String[] args) {
        new Solution1773().countMatches(
                List.of(
                        List.of("phone", "blue", "pixel"),
                        List.of("computer", "silver", "lenovo"),
                        List.of("phone", "gold", "iphone")
                ),
                "color",
                "silver"
        );
    }

    Map<String, Integer> map = new HashMap<>() {{
        put("type", 0);
        put("color", 1);
        put("name", 2);
    }};

    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int index = switch (ruleKey) {
            case "type" -> 0;
            case "color" -> 1;
            case "name" -> 2;
            default -> -1;
        };
        long counted = items.stream().filter(item -> item.get(index).equals(ruleValue)).count();
        return Math.toIntExact(counted);
    }


}