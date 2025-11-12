# Лабораторна робота №2. Робота з рядками в Java

Виконав: **Максимовський Назар Русланович**

Група: **ІМ-31**

Номер залікової книжки: **KB14340342**

---

## 1. Індивідуальне завдання

На основі номера залікової книжки було розраховано наступні варіанти:

* **C3 = 0** (`14340342 % 3 = 0`)
    * **Тип:** `StringBuilder`
* **C17 = 9** (`14340342 % 17 = 9`)
    * **Завдання:** "Задано текст та масив слів. Підрахувати у скількох реченнях зустрічається кожне слово масиву."

**Основна вимога:** Вся обробка тексту (пошук, зміна регістру тощо) має виконуватися виключно методами класу `StringBuilder`. Перетворення в `String` дозволено тільки для початкового введення та фінального виведення даних.

---

## 2. Опис реалізації

Програма `TextProcessor.java` реалізує поставлене завдання:

1.  **Введення:** У методі `main` задаються вхідний текст (`inputText`) та масив слів для пошуку (`wordsToSearch`).
2.  **Розділення:** Текст ділиться на речення за допомогою `split("[.!?]\\s*")`.
3.  **Перетворення:** Кожне речення негайно конвертується в `StringBuilder` і додається до `List<StringBuilder>`.
4.  **Обробка:** Для кожного слова з масиву програма ітерує по списку речень. Пошук слова в реченні (`StringBuilder`) виконується методом `containsWordCaseInsensitive`.
5.  **Вимога C3:** Цей метод реалізовано з дотриманням вимоги. Він створює тимчасовий `StringBuilder` у нижньому регістрі і шукає в ньому слово, перевіряючи межі (щоб "Java" не знаходилось у "JavaScript"). **Конвертація в `String` для обробки не використовується.**
6.  **Обробка винятків:** Програма має `try-catch` блок для обробки `NullPointerException` (якщо текст `null`) та інших непередбачуваних помилок.

---

## 3. Як запустити

1.  **Клонувати репозиторій:**
    ```bash
    git clone https://github.com/gothicenemy/Java-lab2
    ```
2.  **Перейти в директорію:**
    ```bash
    cd Java-lab2
    ```
3.  **Скомпілювати файл:**
    ```bash
    javac TextProcessor.java
    ```
4.  **Запустити програму:**
    ```bash
    java TextProcessor
    ```

---

## 4. Приклад роботи (тест на англійському тексті)
```
--- Text Analysis ---
Input text: This is the first sentence. This is the second sentence, which contains the word 'Java'. The third sentence also has 'Java' and the word 'code'. Java is a programming language. JavaScript is another language. This final sentence has no keywords.
Sentences to analyze: 6
Words to search for: Java, sentence, code, word, language
---------------------------
The word 'Java' was found in 3 sentences.
The word 'sentence' was found in 4 sentences.
The word 'code' was found in 1 sentences.
The word 'word' was found in 2 sentences.
The word 'language' was found in 2 sentences.

Process finished with exit code 0
```
