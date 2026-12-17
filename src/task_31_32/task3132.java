package task_31_32;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;


/*
    Wczytaj plik o nazwie info.txt i stwórz listę słów które się w nim znajdują. (zwróć uwagę
    czym dzielone są słowa). Następnie za pomocą pętli for-each zlicz ilość słów, które mają
    więcej niż 8 liter

    Wykonaj ponownie drugą część wcześniejszego zadania (zliczanie słów), tym razem używając
    strumieni zamiast pętli for-each. Wykorzystaj metody .stream(), .filter() i .count().
 */
public class task3132 {
    public static void main(String[] args) {
        try {
            String text = Files.readString(Path.of("src/task_31_32/info.txt"));
            String[] words = text.split("[^\\p{L}]+");
            for (String word : words) {
                System.out.println(word);
            }
//            int count = 0;
//            for (String word : words) {
//                if (word.length()>8)
//                    count++;
//            }
            long count = Stream.of(words).filter(w -> w.length() > 8).count();
            System.out.println(count);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
