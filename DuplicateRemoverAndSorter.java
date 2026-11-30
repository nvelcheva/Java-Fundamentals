import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateRemoverAndSorter {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 5, 8, 2, 1, 8, 3);

        List<Integer> uniqueSortedNumbers = numbers.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(uniqueSortedNumbers);
    }
}