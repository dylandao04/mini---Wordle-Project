package wordle_proj;

/*
 * Creates the text graphic for the Wordle game.
 */
public class Graphic {
    private String s_word; // the secret word to guess
    public Graphic(String secret_word){
        s_word = secret_word.trim().toLowerCase(); // normalize the secret word
    }
    public void printGraphic(String guess){
        //String input = guess.trim().toLowerCase();

        char[] guessChar = guess.toCharArray();
        char[] secretChar = s_word.toCharArray();


        //List<Character> graph = new ArrayList<>();
        // for (int i = 0; i < 5; i++){
        //     char g1 = input.charAt(i);
        //     char s1 = secret_chars.get(i);
        //     if (g1 == s1){ //letter in the correct spot
        //         System.out.print("o");
        //     }
        //     else if (secret_chars.contains(g1)) { //letter in the wrong spot (still have to fix if there are double)
        //         System.out.print("x");
        //     } else {
        //         System.out.print("-"); //none
        //     }
        // }
        // System.out.println();

        boolean used[] = new boolean[5]; // to track if a letter has been used in the guess
        String result[] = new String[5];

        for (int i = 0; i < 5; i++) {
            if (guessChar[i] == secretChar[i]){
                result[i] = "o";
                used[i] = true; // mark as used
            }
        }

        for (int i = 0; i < 5; i++){
            if (result[i] == null){
                boolean found =  false;
                for (int j = 0; j < 5; j++) {
                    if (guessChar[i] == secretChar[j] && !used[j]) {
                        found = true;
                        used[j] = true; // mark as used
                        break;
                    }
                }
                result[i] = found ? "x" : "-";
            }
        }

        for (String res : result) {
            System.out.print(res);
        }
        System.out.println();
    }
}
