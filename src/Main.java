//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
    int result = romanToInt("XXIVII");

}

public static void bubbleSort(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        boolean swapped = false;
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                // swap
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) break; // optimization
    }
}

public static int[] insertionSort(int[] arr) {
    int n = arr.length;
    for (int i = 1; i < n; i++) {
        int key = arr[i];
        int j = i - 1;

        // shift elements to the right
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j--;
        }

        arr[j + 1] = key;
    }
    return arr;
}


public int[] twoSum(int[] nums, int target) {
    int[] result = new int[2];
    for (int i = 0; i < nums.length - 1; i++) {
        for (int j = i + 1; j < nums.length; j++) {
            if (nums[i] + nums[j] == target) {
                result[0] = i;
                result[1] = j;
                System.out.println(Arrays.toString(result));
                return result;
            }
        }
    }
    return null;
}


public boolean isPalindrome(int x) {
    //int[] digits = String.valueOf(x).chars().map(Character::getNumericValue).toArray();
    //int n = digits.length;
    //boolean isPalindrome = true;
    //for (int i = 0; i < digits.length; i++) {
    //    if (!(digits[i] == digits[n - 1 - i])) {
    //       return  isPalindrome = false;
    //    }
    //}
    //return isPalindrome;

    String xToString = String.valueOf(x);
    String xReversed = new StringBuilder(xToString).reverse().toString();
    return xToString.equals(xReversed);
}

public int lengthOfLongestSubstring(String s) {
    if (s.isEmpty()) {
        return 0;
    }

    char[] charArray = s.toCharArray();
    int lengthMax = 1;

    for (int i = 0; i < charArray.length; i++) {
        Set<Character> setTemp = new HashSet<>();
        setTemp.add(charArray[i]);
        int currentLength = 1;

        for (int j = i + 1; j < charArray.length; j++) {
            if (setTemp.add(charArray[j])) {
                currentLength++;
            } else {
                break;
            }
        }
        lengthMax = Math.max(lengthMax, currentLength);
    }

    return lengthMax;
}

public int romanToInt(String s) {
    char[] charArray = s.toCharArray();

    HashMap<Character, Integer> map = new HashMap<>();
    map.put('I', 1);
    map.put('V', 5);
    map.put('X', 10);
    map.put('L', 50);
    map.put('C', 100);
    map.put('D', 500);
    map.put('M', 1000);

    int sum = 0;

    for (int i = charArray.length - 1; i >= 0; i--) {
        if (i != 0) {
            int current = map.get(charArray[i]);
            int previous = map.get(charArray[i - 1]);

            if (current <= previous) {
                sum += current;
            } else {
                sum = current - previous;
                i--;
            }
        } else {
            sum += map.get(charArray[i]);
        }
    }
    return sum;
}

public String longestCommonPrefix(String[] strs) {

}
