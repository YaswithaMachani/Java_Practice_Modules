public class MoveHyphen {
    public static String moveHyphen(String str, int n) {
        // Check if the input string is null
        if (str == null) {
            return null;
        }

        // StringBuilder to hold hyphens and non-hyphen characters separately
        StringBuilder hyphens = new StringBuilder();
        StringBuilder nonHyphens = new StringBuilder();

        // Traverse each character in the string
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '-') {
                hyphens.append(ch); // Add hyphen to hyphens StringBuilder
            } else {
                nonHyphens.append(ch); // Add non-hyphen character to nonHyphens StringBuilder
            }
        }

        // Combine hyphens at the front followed by non-hyphen characters
        return hyphens.append(nonHyphens).toString();
    }

    public static void main(String[] args) {
        String input = "Move-Hyphens-to-Front";
        int n = input.length();
        String result = moveHyphen(input, n);
        System.out.println(result); // Expected output: "---MoveHyphenstoFront"
    }
}
