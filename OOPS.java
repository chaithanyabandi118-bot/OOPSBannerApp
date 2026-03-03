import java.util.HashMap;
import java.util.Map;

public class OOPS{

    // HashMap to store character patterns
    private static Map<Character, String[]> patternMap = new HashMap<>();

    public static void main(String[] args) {

        loadPatterns();          // Load all letter patterns
        renderBanner("OOPS");    // Render banner word
    }

    // Load all patterns into HashMap
    private static void loadPatterns() {

        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });
    }

    // Render function
    private static void renderBanner(String word) {

        word = word.toUpperCase();

        for (int row = 0; row < 5; row++) {

            for (int col = 0; col < word.length(); col++) {

                String[] pattern = patternMap.get(word.charAt(col));

                if (pattern != null) {
                    System.out.print(pattern[row] + "  ");
                } else {
                    System.out.print("      ");
                }
            }

            System.out.println();
        }
    }
}