package cli.assignment;

import java.util.Scanner;

public class ReplaceSubstring {

    public static String replaceSubstring(String str, String oldStr, String newStr) {
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while ((pos = str.indexOf(oldStr, pos)) >= 0) {
            sb.append(str.substring(0, pos));
            sb.append(newStr);
            str = str.substring(pos + oldStr.length());
            pos = 0;
        }

        sb.append(str);
        return sb.toString();
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String str = sc.nextLine();
       String oldStr=sc.next();
       String newStr = sc.next();
        String replacedStr = replaceSubstring(str, oldStr, newStr);
        System.out.println(replacedStr); // Output: This is a example string with some example words.
    }
}
