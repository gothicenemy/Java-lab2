import java.util.ArrayList;
import java.util.List;

/**
 * Лабораторна робота №2.
 * Виконавець: Максимовський Назар Русланович
 * Група: ІМ-31
 * Варіант: C3=0, C17=9
 */
public class TextProcessor {

    /**
     * Виконавчий метод (main) згідно з завданням
     */
    public static void main(String[] args) {

        String inputText = "This is the first sentence. This is the second sentence, which contains the word 'Java'. " +
                "The third sentence also has 'Java' and the word 'code'. " +
                "Java is a programming language. JavaScript is another language. " +
                "This final sentence has no keywords.";

        String[] wordsToSearch = {"Java", "sentence", "code", "word", "language"};

        try {
            if (inputText == null || wordsToSearch == null) {
                throw new NullPointerException("Input text or word array cannot be null.");
            }
            if (inputText.trim().isEmpty()) {
                System.out.println("Input text is empty. Analysis is not possible.");
                return;
            }

            String[] sentenceStrings = inputText.split("[.!?]\\s*");

            List<StringBuilder> sentences = new ArrayList<>();
            for (String s : sentenceStrings) {
                if (!s.trim().isEmpty()) {
                    sentences.add(new StringBuilder(s));
                }
            }

            System.out.println("--- Text Analysis ---");
            System.out.println("Input text: " + inputText);
            System.out.println("Sentences to analyze: " + sentences.size());
            System.out.println("Words to search for: " + String.join(", ", wordsToSearch));
            System.out.println("---------------------------");

            for (String word : wordsToSearch) {
                int sentenceCount = 0;
                for (StringBuilder sentence : sentences) {
                    if (containsWordCaseInsensitive(sentence, word)) {
                        sentenceCount++;
                    }
                }
                System.out.println("The word '" + word + "' was found in " + sentenceCount + " sentences.");
            }

        } catch (NullPointerException e) {
            System.err.println("ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Дія (C17 = 9): Пошук окремого слова (без урахування регістру) в StringBuilder.
     * Метод використовує ТІЛЬКИ методи StringBuilder для аналізу (indexOf, charAt, length),
     * щоб відповідати вимозі неконвертації в String під час обробки.
     *
     * @param sentence Об'єкт StringBuilder, в якому проводиться пошук.
     * @param word     Слово (String), яке шукаємо.
     * @return true, якщо слово знайдено, інакше false.
     */
    public static boolean containsWordCaseInsensitive(StringBuilder sentence, String word) {

        StringBuilder lowerSentence = new StringBuilder(sentence.length());
        for (int i = 0; i < sentence.length(); i++) {
            lowerSentence.append(Character.toLowerCase(sentence.charAt(i)));
        }

        String lowerWord = word.toLowerCase();
        int index = lowerSentence.indexOf(lowerWord);

        while (index != -1) {
            boolean startBoundary = (index == 0) ||
                    !Character.isLetterOrDigit(lowerSentence.charAt(index - 1));

            int endOfWordIndex = index + lowerWord.length();
            boolean endBoundary = (endOfWordIndex == lowerSentence.length()) ||
                    !Character.isLetterOrDigit(lowerSentence.charAt(endOfWordIndex));

            if (startBoundary && endBoundary) {
                return true;
            }

            index = lowerSentence.indexOf(lowerWord, index + 1);
        }
        return false;
    }
}
