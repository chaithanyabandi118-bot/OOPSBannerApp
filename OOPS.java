public class OOPS {

    // Static Inner Class to store character and pattern
    static class CharacterPatternMap {
        private char character;
        private String[] pattern;

        // Constructor
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter
        public String[] getPattern() {
            return pattern;
        }

        public char getCharacter() {
            return character;
        }
    }

    // Method to return pattern map
    public static CharacterPatternMap[] getCharacterPatterns() {
        return new CharacterPatternMap[]{
                new CharacterPatternMap('O', new String[]{
                        " * ",
                        "*   *",
                        "*   *",
                        "*   *",
                        " * "
                }),

                new CharacterPatternMap('P', new String[]{
                        "** ",
                        "*  *",
                        "** ",
                        "*  ",
                        "*  "
                }),

                new CharacterPatternMap('S', new String[]{
                        " **",
                        "*  ",
                        " * ",
                        "  *",
                        "** "
                })
        };
    }

    // Method to print banner using StringBuilder for efficiency
    public static void printBanner(String word) {
        CharacterPatternMap[] patterns = getCharacterPatterns();
        int height = 5;

        for (int row = 0; row < height; row++) {
            StringBuilder line = new StringBuilder();
            for (char ch : word.toCharArray()) {
                for (CharacterPatternMap map : patterns) {
                    if (map.getCharacter() == ch) {
                        line.append(map.getPattern()[row]).append(" ");
                        break;
                    }
                }
            }
            System.out.println(line.toString());
        }
    }

    public static void main(String[] args) {
        printBanner("OOPS");
    }
}
