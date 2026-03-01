public class OOPS {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static CharacterPatternMap getCharacterPattern(char ch) {

        CharacterPatternMap[] patterns = {

                new CharacterPatternMap('O', new String[]{
                        " ***** ",
                        " *   * ",
                        " *   * ",
                        " *   * ",
                        " *   * ",
                        " *   * ",
                        " ***** "
                }),

                new CharacterPatternMap('P', new String[]{
                        " ***** ",
                        " *   * ",
                        " ***** ",
                        " *     ",
                        " *     ",
                        " *     ",
                        " *     "
                }),

                new CharacterPatternMap('S', new String[]{
                        " ***** ",
                        " *     ",
                        " ***** ",
                        "     * ",
                        "     * ",
                        " *   * ",
                        " ***** "
                })
        };

        for (CharacterPatternMap cp : patterns) {
            if (cp.getCharacter() == ch) {
                return cp;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        String word = "OOPS";

        CharacterPatternMap[] selectedPatterns =
                new CharacterPatternMap[word.length()];

        for (int i = 0; i < word.length(); i++) {
            selectedPatterns[i] = getCharacterPattern(word.charAt(i));
        }

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (CharacterPatternMap cp : selectedPatterns) {
                line.append(cp.getPattern()[row]).append(" ");
            }

            System.out.println(line);
        }
    }
}