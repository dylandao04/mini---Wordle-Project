package wordle_proj;
/*
 * Wordle Game Implementation
 * @author Dylan Dao
 * @version 1.0
 * August 2025
 */

import java.util.*;
import java.io.*;

public class Wordle {
    public List<String> valid_words;
    public String secret_word; //the word to guess
    public static int attempts = 1; //number of attempts made by the player
    public Wordle() {
        valid_words = load_Valid_Words();
        attempts = 1;
        secret_word = getRandomWord(); //get a random word from the list
    }
        
    public static void main(String[] args) {
        Wordle game = new Wordle();
        System.out.println("Welcome to wordle! You will have 6 guesses!");
        System.out.println(" o: is a correct letter.\n x: is a letter in the wrong position.\n -: is not in the word.");
        System.out.println("The secret word has been chosen. Start guessing!");
        //System.out.println(game.getSecretWord());
        Scanner scanner = new Scanner(System.in);
        Graphic word_graphic = new Graphic(game.getSecretWord());
        while (attempts <= 6) { // allow up to 6 attempts
            {
                System.out.print("Attempt " + attempts + ": Enter your guess (5-letter word): \n");

                String input = scanner.nextLine().trim().toLowerCase(); // read user input
                
                if (game.guess(input)) {
                    word_graphic.printGraphic(input);
                    System.out.println("Congratulations! You have guessed the secret word: " + game.getSecretWord());
                    scanner.close();
                    break; // correct
                }
                else if (game.isValidWord(input)) {
                    word_graphic.printGraphic(input);
                }
            }
        }
        scanner.close();
        return;
    }
    private List<String> load_Valid_Words(){
        try {
            valid_words = new ArrayList<String>();
            File myObj = new File("wordle_proj/valid-wordle-words.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) { //go through the file line by line
                String data = myReader.nextLine(); // each line is a word
                data = data.trim(); // remove any leading or trailing whitespace
                valid_words.add(data); // add the word to the list
            }
            myReader.close();
            return valid_words;

        } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
        return null; //does not work
    }

    public Boolean isValidWord(String input){
        if (input == null || input.length() != 5) {
            return false; // Invalid if input is null or not exactly 5 characters
        }
        return valid_words.contains(input);
        }
        /**
         * Get a random word from the list of good words because I dont know that many words.
         * @return A random good word.
         */
        public String getRandomWord() {
        List<String> good_words = new ArrayList<>();
        try {
            File myObj = new File("wordle_proj/good_words.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) { //go through the file line by line
                String data = myReader.nextLine(); // each line is a word
                data = data.trim(); // remove any leading or trailing whitespace
                good_words.add(data); // add the word to the list
            }
            myReader.close();

            Random rand = new Random();
            int randomIndex = rand.nextInt(good_words.size());
            return good_words.get(randomIndex);

        } catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
        return null; //does not work
    }

    public String getSecretWord() {
        return secret_word;
    }

    public List<String> getValidWords() {
        return valid_words;
    }

    public Boolean guess(String input){
        String guess = input.trim().toLowerCase(); // normalize input
        String secret_word = getSecretWord().trim().toLowerCase(); // get the secret word
        if (!isValidWord(guess)){
            System.out.println("Invalid word, please try again.");
            return false; // Invalid guess
        }
        if (guess.equals(secret_word)){
            
            return true; // Correct guess
        }
        else {
            System.out.println("Incorrect guess. Try again.");
            attempts++;
            return false; // Incorrect guess
        }
    }
    
}
