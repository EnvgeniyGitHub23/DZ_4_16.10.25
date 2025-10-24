/*
1. Создать массив с набором слов (10-20 слов, должны встречаться повторяющиеся).
    Найти и вывести список уникальных слов, из которых состоит массив.
    Посчитать, сколько раз встречается каждое слово


2. Написать простой класс Телефонный Справочник, который хранит в себе список фамилий и телефонных номеров.
    В этот телефонный справочник с помощью метода add() можно добавлять записи,
    а с помощью методы get() искать номер телефона по фамилии. Следует учесть,
    что под одной фамилией может быть несколько телефонов (в случае однофамильцев),
    тогда при запросе такой фамилии должны выводиться все телефоны. Не забыть про использование интерфейса.
 */

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // 1 ----------------------------------------------------------------------------------------------------------

        // Исходныйц массив
        String[] array = {"стол", "кровать", "стол", "стул", "чашка", "кофе", "кофе", "окно", "монитор", "монитор",
                "ноутбук", "стол", "телефон", "наушники", "часы", "стол", "ноутбук", "стена", "наушники", "клавиатура"};

        // Ключем будут слова, а значенеим их периодичность
        HashMap<String, Integer> map = new HashMap<>();

        for (String word : array) {
            if (map.containsKey(word)) { // если такое слово уже есть, то кладем его же, но со сзначением +1
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);       // если такого слова нет, то кладем его со значениме 1
            }
        }

        System.out.println("Слова с указанием количество их повторений:");
        map.forEach((word, count) -> System.out.println(word + ": " + count));

        System.out.println("\nCлова, которе в исходном массиве встречаются только один раз:");
        map.forEach((word, value) -> {
            if (value == 1) {
                System.out.println(word);
            }
        });


        // 2 ----------------------------------------------------------------------------------------------------------
        System.out.println("\n************************************************");

        Telephones myTelBook = new Telephones();
        myTelBook.get("Петров");
        myTelBook.add("Иванов", "812-123456");
        myTelBook.get("Иванов");

        myTelBook.map.forEach((lastName, list) -> {
                    System.out.println(lastName + ": ");
                    list.forEach((tel) -> System.out.println(tel));
                }
        );

        myTelBook.add("Иванов", "812-654321");
        myTelBook.map.forEach((lastName, list) -> {
                    System.out.println(lastName + ": ");
                    list.forEach((tel) -> System.out.println(tel));
                }
        );
        myTelBook.add("Иванов", "812-123456");
        myTelBook.map.forEach((lastName, list) -> {
                    System.out.println(lastName + ": ");
                    list.forEach((tel) -> System.out.println(tel));
                }
        );

    }
}
