package task2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;

/*
Przy pomocy metod .generate() i .limit() stwórz strumień generujący 100 losowych całkowitoliczbowych wartości z przedziału od 1 do 100. Zachowaj te wartości.
Następnie, korzystając z wcześniej poznanych metod do obsługi strumieni oraz wiedzy na
temat kolekcji, stwórz mapę, której kluczami będą kolejne liczby, a wartościami ilość ich
wystąpień. Wyświetl tę mapę.
 */
public class task2 {
    public static void main(String[] args) {
        List<Integer> nums = Stream.generate(() -> (int)(Math.random()*100)+1).limit(100).toList();
        Map<Integer, Integer> map = new TreeMap<>();
        for (Integer num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println(map);


    }
}
