package leetcode.problems;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
给你一个数组 items ，其中 items[i] = [typei, colori, namei] ，描述第 i 件物品的类型、颜色以及名称。

另给你一条由两个字符串 ruleKey 和 ruleValue 表示的检索规则。

如果第 i 件物品能满足下述条件之一，则认为该物品与给定的检索规则 匹配 ：

ruleKey == "type" 且 ruleValue == typei 。
ruleKey == "color" 且 ruleValue == colori 。
ruleKey == "name" 且 ruleValue == namei 。
统计并返回 匹配检索规则的物品数量 。
 */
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