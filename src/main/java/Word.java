import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Word {
   private final static int MAX_UNIQUE_WORDS_COUNT = 1000;
   public static void main(String[] args) {
      String filePath = "C:\\Users\\user\\IdeaProjects\\Borozniak_Project\\src\\main\\resources\\text.txt";
      //масив для збереження унікальних слів
      String[] words = new String[MAX_UNIQUE_WORDS_COUNT];
      //масив для підрахунку унікальних слів
      int[] counts = new int[MAX_UNIQUE_WORDS_COUNT];
      int totalWords = 0;
      int uniqueWordsCount = 0;

      try {
         BufferedReader reader = new BufferedReader(new FileReader(filePath));
         String line;

         while ((line = reader.readLine()) != null) {
            //розбиття рядка на слова
            StringTokenizer tokenizer = new StringTokenizer(line, " \t\n\r\f.,:;!?()[]{}\"'\\/|*<>#%^&+=—-");

            while (tokenizer.hasMoreTokens()) {
               String word = tokenizer.nextToken().toLowerCase(); //переводимо слова в нижній регістр
               totalWords++;
               // шукаємо слово серед уже знайдених унікальних слів
               boolean found = false;
               for (int i = 0; i < uniqueWordsCount; i++) {
                  if (words[i].equals(word)) {
                     counts[i]++; //якщо слово вже є, збільшуємо його лічильник
                     found = true;
                     break;
                  }
               }
               //якщо слово не знайдемо записуємо його до унікальних слів
               if (!found) {
                  if (uniqueWordsCount < MAX_UNIQUE_WORDS_COUNT) {
                     words[uniqueWordsCount] = word;
                     counts[uniqueWordsCount] = 1;
                     uniqueWordsCount++;
                  } else {
                     System.out.println("Unique word limit reached.");
                  }
               }
            }
         }

         reader.close();

         System.out.println("Total number of words: " + totalWords);
         System.out.println("Number of unique words: " + uniqueWordsCount);

         //сортування унікальних слів
         for (int i = 0; i < uniqueWordsCount - 1; i++) {
            for (int j = i + 1; j < uniqueWordsCount; j++) {
               if (words[i].compareTo(words[j]) > 0) {
                  String tempWord = words[i];
                  words[i] = words[j];
                  words[j] = tempWord;

                  int tempCount = counts[i];
                  counts[i] = counts[j];
                  counts[j] = tempCount;
               }
            }
         }

         System.out.println("Unique words:");
         for (int i = 0; i < uniqueWordsCount; i++) {
            System.out.println(words[i] + ": " + counts[i]);
         }

      } catch (IOException e) {
         System.out.println("Error while reading file: " + e.getMessage());
      }
   }
}