public class uc7BannerApp {public class UC7BannerApp {

    static class CharacterPattern {
        char character;
        String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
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

    public static CharacterPattern[] createPatterns(){

        return new CharacterPattern[]{
                new CharacterPattern('O', new String[]{
                        " *** ",
                        "*   *",
                        "*   *",
                        "*   *",
                        " *** "
                }),

                new CharacterPattern('P', new String[]{
                        "**** ",
                        "*   *",
                        "**** ",
                        "*    ",
                        "*    "
                }),

                new CharacterPattern('S', new String[]{
                        " ****",
                        "*    ",
                        " *** ",
                        "    *",
                        "**** "
                })
        };
    }

    public static String[] getPattern(char c, CharacterPattern[] patterns){
        for(CharacterPattern p: patterns){
            if(p.getCharacter()==c){
                return p.getPattern();
            }
        }
        return null;
    }

    public static void printMessage(String message, CharacterPattern[] patterns){

        int height = patterns[0].getPattern().length;

        for(int i=0;i<height;i++){
            for(char c: message.toCharArray()){
                String[] pattern = getPattern(c,patterns);
                System.out.print(pattern[i]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){

        CharacterPattern[] patterns = createPatterns();
        printMessage("OOPS",patterns);

    }
}
    
}
