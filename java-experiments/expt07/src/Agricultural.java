import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Agricultural {

    public static void main(String[] args) {
        // 各部门的报销明细：键为部门名称，值为该部门的报销金额集合
        Map<String, List<Double>> expenses = initExpenses();

        // 各部门合计金额
        Map<String, Double> budget = buildBudget(expenses);

        // 输出统计结果
        printBudget(budget);
    }

    /** 初始化三个部门的报销明细 */
    private static Map<String, List<Double>> initExpenses() {
        Map<String, List<Double>> expenses = new LinkedHashMap<>();

        List<Double> rice = new ArrayList<>();      // 水稻部门实际总预算集合
        rice.add(50.20);                           // 小李本月报销 50.2 元
        rice.add(29.58);                           // 小王本月报销 29.58 元
        rice.add(20.32);                           // 小张本月报销 20.32 元
        expenses.put("水稻", rice);

        List<Double> wheat = new ArrayList<>();     // 小麦部门的总预算集合
        wheat.add(13.12);                          // 小赵本月报销 13.12 元
        wheat.add(66.66);                          // 小钱本月报销 66.66 元
        wheat.add(10.12);                          // 小孙本月报销 10.12 元
        expenses.put("小麦", wheat);

        List<Double> corn = new ArrayList<>();      // 玉米部门的实际总预算集合
        corn.add(30.32);                           // 小赵本月报销 30.32 元
        corn.add(95.32);                           // 小钱本月报销 95.32 元
        corn.add(14.93);                           // 小孙本月报销 14.93 元
        expenses.put("玉米", corn);

        return expenses;
    }

    /** 使用迭代器计算各部门的实际报销金额 */
    private static Map<String, Double> buildBudget(Map<String, List<Double>> expenses) {
        Map<String, Double> budget = new LinkedHashMap<>();
        Iterator<String> keyIterator = expenses.keySet().iterator();
        while (keyIterator.hasNext()) {          // 迭代器判断下一个元素是否有值
            String key = keyIterator.next();     // 拿到下一个元素的 key
            budget.put(key, sumByIterator(expenses.get(key)));
        }
        return budget;
    }

    /** 用迭代器对某个部门的报销金额求和 */
    private static double sumByIterator(List<Double> list) {
        double sum = 0.0;
        Iterator<Double> iterator = list.iterator();
        while (iterator.hasNext()) {
            sum += iterator.next();
        }
        return sum;
    }

    /** 遍历 Map 输出各部门合计金额与总花费 */
    private static void printBudget(Map<String, Double> budget) {
        System.out.println("本月各部门总费用");
        Iterator<String> budgetIterator = budget.keySet().iterator();
        double total = 0.0;                      // 所有部门一共实际花费总金额
        while (budgetIterator.hasNext()) {       // 迭代器判下一个元素是否有值
            String key = budgetIterator.next();  // 拿到下一个元素的 key
            System.out.println(key + " 部门本月一共报销了："
                    + String.format("%.2f", budget.get(key)) + " 元");
            total += budget.get(key);            // 拿到该 key 对应的具体值
        }
        System.out.println();
        System.out.println("合计：本月农业部门一共花费 "
                + String.format("%.2f", total) + " 元");
    }
}
