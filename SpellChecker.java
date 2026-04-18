import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Run the spell checker from the command line.
 */
public class SpellChecker {
  private static final String DEFAULT_DICTIONARY = "words.txt";
  private WordValidation validator;

  /**
   * Create a spell checker object.
   *
   * This constructor uses the default dictionary file.
   */
  public SpellChecker() 
  {
    this(DEFAULT_DICTIONARY);
  }

  /**
   * Create a spell checker object using a particular dictionary file.
   *
   * 
   * @param filename the dictionary file to use
   */
  public SpellChecker(String filename) {
    this.validator = new WordValidation(filename);
  }

  /**
   * Check one word and print the result.
   *
   * @param word the word to check
   */
  public void checkWord(String word) {
    if (this.validator.containsWord(word)) {
      System.out.println("'" + word + "' is spelled correctly.");
    } else {
      System.out.println("Not found: " + word);
      System.out.println("  Suggestions: " + checkSpelling(word).get(word));
    }
  }

  /**
   * Check the spelling of one word and return any suggestions.
   *
   * @param query the word to check
   * @return a map from the misspelled query to its suggestions
   */
  public Map<String, HashSet<String>> checkSpelling(String query) {
    HashSet<String> suggestions = new HashSet<>(this.validator.nearMisses(query));
    Map<String, HashSet<String>> result = new HashMap<>();

    if (!this.validator.containsWord(query)) {
      result.put(query, suggestions);
    }

    return result;
  }

  /**
   * Launch the spell checker in argument mode or standard-input mode.
   *
   * With arguments: checks each word passed on the command line.
   * Without arguments: reads words from standard input, reporting each
   * misspelling once.
   *
   * @param args command-line arguments to spell-check
   */
  public static void main(String[] args) {
    SpellChecker checker = new SpellChecker();

    if (args.length > 0) {
      for (String word : args) {
        checker.checkWord(word);
      }
    } else {
      Set<String> reported = new HashSet<>();
      Scanner scanner = new Scanner(System.in);
      while (scanner.hasNext()) {
        String raw = scanner.next();
        String word = raw.toLowerCase().replaceAll("[^a-z0-9]", "");
        if (word.isEmpty()) {
          continue;
        }
        if (!checker.validator.containsWord(word) && !reported.contains(word)) {
          reported.add(word);
          System.out.println("Not found: " + word);
          System.out.println("  Suggestions: " + checker.validator.nearMisses(word));
        }
      }
      scanner.close();
    }
  }
}
