import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * Store valid words and generate suggestions for misspelled words.
 */
public class WordValidation implements SpellingOperations {
  private Dictionary dictionary;

  /**
   * Create a validator from a dictionary file.
   *
   * @param filename the file containing valid words
   */
  public WordValidation(String filename) {
    this.dictionary = new HashSetDictionary();
    try (Scanner scanner = new Scanner(new File(filename))) {
      while (scanner.hasNext()) {
        String word = scanner.next().toLowerCase().replaceAll("[^a-z0-9]", "");
        if (!word.isEmpty()) {
          this.dictionary.add(word);
        }
      }
    } catch (FileNotFoundException e) {
      throw new IllegalArgumentException("Cannot locate file: " + filename, e);
    }
  }

  /**
   * Check whether the dictionary contains a word.
   *
   * @param query the word to check
   * @return true if the word is in the dictionary
   */
  public boolean containsWord(String query) {
    String cleaned = query.toLowerCase().replaceAll("[^a-z0-9]", "");
    return this.dictionary.contains(cleaned);
  }

  /**
   * Generate valid near misses for a query word.
   *
   * @param query the word to check
   * @return a set of valid suggestions that are one edit away
   */
  public Set<String> nearMisses(String query) {
    String word = query.toLowerCase().replaceAll("[^a-z0-9]", "");
    Set<String> suggestions = new HashSet<>();

    // 1. Deletions: remove one letter
    for (int i = 0; i < word.length(); i++) {
      String candidate = word.substring(0, i) + word.substring(i + 1);
      if (this.dictionary.contains(candidate)) {
        suggestions.add(candidate);
      }
    }

    // 2. Insertions: insert one letter at any position
    for (int i = 0; i <= word.length(); i++) {
      for (char c = 'a'; c <= 'z'; c++) {
        String candidate = word.substring(0, i) + c + word.substring(i);
        if (this.dictionary.contains(candidate)) {
          suggestions.add(candidate);
        }
      }
    }

    // 3. Substitutions: replace one character with another
    for (int i = 0; i < word.length(); i++) {
      for (char c = 'a'; c <= 'z'; c++) {
        if (c != word.charAt(i)) {
          String candidate = word.substring(0, i) + c + word.substring(i + 1);
          if (this.dictionary.contains(candidate)) {
            suggestions.add(candidate);
          }
        }
      }
    }

    // 4. Transpositions: swap two adjacent characters
    for (int i = 0; i < word.length() - 1; i++) {
      String candidate = word.substring(0, i)
          + word.charAt(i + 1)
          + word.charAt(i)
          + word.substring(i + 2);
      if (this.dictionary.contains(candidate)) {
        suggestions.add(candidate);
      }
    }

    // 5. Splits: divide into two valid words
    for (int i = 1; i < word.length(); i++) {
      String left = word.substring(0, i);
      String right = word.substring(i);
      if (this.dictionary.contains(left) && this.dictionary.contains(right)) {
        suggestions.add(left + " " + right);
      }
    }

    return suggestions;
  }
}
