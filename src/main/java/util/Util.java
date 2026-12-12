package util;

public class Util {
    /**
     * Converts each word in a string to title case
     * @param str The input string
     * @return The input string in title case
     */
    public static String toTitleCase(String str) {
        String titleCaseStr = "";
        String[] words = str.split(" ");

        for (String word : words) {
            String upperCaseLetter = word.substring(0, 1).toUpperCase();
            String lowerCaseEndPart = word.substring(1).toLowerCase();
            titleCaseStr += upperCaseLetter + lowerCaseEndPart + " ";
        }

        return titleCaseStr.substring(0, titleCaseStr.length() - 1);
    }
}
