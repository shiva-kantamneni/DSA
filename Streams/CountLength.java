package Streams;

import java.util.List;
import java.util.stream.Collectors;

public class CountLength {
     public static void main(String[] args) {
        List<String> words = List.of("elephant", "dog", "parrot", "tiger", "ant");
        long count=words.stream().filter(word -> word.length()>5).count();
        System.out.println(count);
    }
}
