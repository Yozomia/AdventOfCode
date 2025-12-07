package Day5;

import java.util.ArrayList;
import java.util.List;

public class Validator {
    private static final String alphabet = "abcdefghijklmnopqrstuvwxyz";
    private static final String vowels = "aeiou";
    private static final List<String> invalidStrings = new ArrayList<>();

    static {
        invalidStrings.add("ab");
        invalidStrings.add("cd");
        invalidStrings.add("pq");
        invalidStrings.add("xy");
    }

    public static boolean containsVowels(String wordToValidate, int nbVowelsNeeded){
        int nbVowels = 0;
        for (int i = 0; i < vowels.length(); i++){
            String currentString = wordToValidate;
            String currentVowel = vowels.substring(i, i + 1);
            for (int index = currentString.indexOf(currentVowel); index >= 0; index = currentString.indexOf(currentVowel)) {
                nbVowels++;
                if (nbVowels >= nbVowelsNeeded) {
                    return true;
                } else if (index + 1 < currentString.length()){
                    currentString = currentString.substring(index + 1);
                } else {
                    currentString = "";
                }
            }
        }
        return false;
    }

    public static boolean containsInvalidString(String wordToValidate, int nbChainNeeded){
        int nbChain = 0;
        for (String invalidString : invalidStrings){
            if (wordToValidate.contains(invalidString)){
                nbChain++;
                if (nbChain >= nbChainNeeded) return true;
            }
        }
        return false;
    }

    public static boolean containsLettersChain(String wordToValidate, int numberOfLetter, int numberOfRepeat, int nbChainNeeded){
        int nbChain = 0;
        for (int noChar = 0; noChar <= alphabet.length() - numberOfLetter; noChar++){
            String searchString = alphabet.substring(noChar, noChar + numberOfLetter);
            for (int i = 1 ; i < numberOfRepeat ; i++){
                searchString += searchString;
            }
            if (wordToValidate.contains(searchString)){
                nbChain++;
                if (nbChain >= nbChainNeeded) return true;
            }
        }
        return false;
    }

    public static boolean part1Validator(String wordToValidate){
        return containsVowels(wordToValidate, 3) &&
               containsLettersChain(wordToValidate, 1, 2, 1) &&
               !containsInvalidString(wordToValidate, 1);
    }

    public static boolean step2Validation1(String wordToValidate){
        /*It contains a pair of any two letters that appears at least twice in the string without overlapping,
        like xyxy (xy) or aabcdefgaa (aa), but not like aaa (aa, but it overlaps)*/
        int nbChain = 0;
        final int numberOfLetter = 2;
        for (int noChar = 0; noChar <= (wordToValidate.length() - numberOfLetter * 2); noChar++){
            String searchString = wordToValidate.substring(noChar, noChar + numberOfLetter);
            String newString = wordToValidate.substring(noChar + numberOfLetter);
            if (newString.contains(searchString)){
                return true;
            }
        }
        return false;
    }

    public static boolean step2Validation2(String wordToValidate){
        /* It contains at least one letter which repeats with exactly one letter between them, like xyx, abcdefeghi (efe), or even aaa. */
        int nbChain = 0;
        for (int noChar = 0; noChar < wordToValidate.length() - 2; noChar++){
            if (wordToValidate.charAt(noChar) == wordToValidate.charAt(noChar+2)){
                 return true;
            }
        }
        return false;
    }

    public static boolean part2Validator(String wordToValidate){
        return step2Validation1(wordToValidate) &&
               step2Validation2(wordToValidate);
    }

}
