public class Main {

    private static String repeatString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static boolean endsWithEd(String str) {
        if (str == null || str.length() < 2) {
            return false;
        }
        return str.endsWith("ed");
    }

    public static int sumDigits(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }

        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                sum += Character.getNumericValue(ch);
            }
        }
        return sum;
    }

    public static int maxBlockLength(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }

        int maxLength = 0;
        int currentLength = 1;

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                currentLength++;
            } else {
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                }
                currentLength = 1;
            }
        }

        if (currentLength > maxLength) {
            maxLength = currentLength;
        }

        return maxLength;
    }

    public static void printWords(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }

        String[] words = str.trim().split("\\s+");

        System.out.println("Вивід слів:");
        for (String word : words) {
            if (!word.isEmpty()) {
                System.out.println("Слово: " + word);
            }
        }
    }

    public static String weaveStrings(String strA, String strB) {
        if (strA == null) strA = "";
        if (strB == null) strB = "";

        int maxLength = Math.max(strA.length(), strB.length());

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < maxLength; i++) {
            if (i < strA.length()) {
                result.append(strA.charAt(i));
            }
            if (i < strB.length()) {
                result.append(strB.charAt(i));
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        // 1. endsWithEd
        System.out.println("Результат 1: " + endsWithEd("fixed"));
        System.out.println("Результат 1: " + endsWithEd("tested"));
        System.out.println("Результат 1: " + endsWithEd("test"));

        // 2. sumDigits
        System.out.println("Результат 2: " + sumDigits("abc123xyz"));
        System.out.println("Результат 2: " + sumDigits("a5b3c1d"));
        System.out.println("Результат 2: " + sumDigits("hello"));

        // 3. maxBlockLength
        System.out.println("Результат 3: " + maxBlockLength("aaBCS"));
        System.out.println("Результат 3: " + maxBlockLength("abbbbcccaa"));
        System.out.println("Результат 3: " + maxBlockLength("X"));

        // 4. printWords
        printWords("Іван Іванович Іванов");

        // 5. weaveStrings
        String strA = "Вася";
        String strB = "12345678";
        String woven = weaveStrings(strA, strB);
        System.out.println("Результат 5: " + woven);
    }
}