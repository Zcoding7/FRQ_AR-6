import java.util.ArrayList;

public class LetterCasePermutation {
    public static void main(String[] args) {
        String s = "a1b2";
        ArrayList<String> result = new ArrayList<>();
        generate(s.toCharArray(), 0, result);
        System.out.println(result);
    }

    static void generate(char[] arr, int i, ArrayList<String> result) {
        if (i == arr.length) {
            result.add(new String(arr));
            return;
        }
        if (Character.isLetter(arr[i])) {
            arr[i] = Character.toLowerCase(arr[i]);
            generate(arr, i + 1, result);
            arr[i] = Character.toUpperCase(arr[i]);
            generate(arr, i + 1, result);
        } else {
            generate(arr, i + 1, result);
        }
    }
}