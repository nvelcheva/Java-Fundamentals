import java.util.Arrays;

public class SUarrays {
    //1
    public class ArraySum {
    public static int sum(int[] numbers) {
        int total = 0;
        if (numbers != null) {
            for (int num : numbers) {
                total += num;
            }
        }
        return total;
    }
}
//2
public class ArrayMultiplier {
    public static void multiply(int[] numbers, int factor) {
        if (numbers != null) {
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] *= factor;
            }
        }
    }
}

//3
public class ArrayCompare {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};

        System.out.println(Arrays.equals(arr1, arr2)); 

        System.out.println(arr1 == arr2);             
    }
}
//4
public class Main {
    public static void main(String[] args) {
        int[] numbers = {8, 3, 1, 9, 4, 2};
        
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));
        
        int result = Arrays.binarySearch(numbers, 4);
        System.out.println(result);
    }
}
//5
public class LinearSearchExample {
    
    public static int linearSearch(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {8, 3, 1, 9, 4, 2};
        
        System.out.println(linearSearch(numbers, 4)); 
        System.out.println(linearSearch(numbers, 5)); 
    }
}
//6
public static void reverseArray(int[] array) {
    if (array == null) {
        return;
    }
    int left = 0;
    int right = array.length - 1;
    while (left < right) {
        int temp = array[left];
        array[left] = array[right];
        array[right] = temp;
        left++;
        right--;
    }
}
//7
public static int countOccurences(int[] numbers, int n) {
    if (numbers == null) {
        return 0;
    }
    int count = 0;
    for (int num : numbers) {
        if (num == n) {
            count++;
        }
    }
    return count;
}
}

