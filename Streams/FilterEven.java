package Streams;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FilterEven {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> even=nums.stream().filter(n -> n%2 ==0).collect(Collectors.toList());
        System.out.println(even);
    }
    
}
