import java.util.HashMap;
import java.util.HashSet;


public class Telephones implements iTelephones {

    private int size;
    private HashMap<String, HashSet<String>> map;

    public Telephones() { // в конструкторе инициализируем поля
        size = 0;
        map = new HashMap<String, HashSet<String>>();
    }

    @Override
    public void add(String lastName, String phone) {

        // простые проверки на корректность данных
        if (lastName == null || lastName.trim().isEmpty()) {
            System.out.println("ОШИБКА: Не заполнена фамилия, запись не добавлена");
            return;
        }
        if (phone == null || phone.trim().isEmpty()) {
            System.out.println("ОШИБКА: Не заполнен телфон, запись не добавлена");
            return;
        }

        // если такой фамилии еще нет, то добавляем запись (перед этим инициализируем hashSet)
        if (!map.containsKey(lastName)) {
            map.put(lastName, new HashSet<String>());
            map.get(lastName).add(phone); // добавляем телефон
            System.out.println("Запись с фамилией: " + lastName + " успешно добавлена");
        } else {
            map.get(lastName).add(phone); // иначе к фамилии добавляем второй телефон
            System.out.println("Человек с такой фамилией уже есть. Дополнительный телефон успешно добавлен");
        }

        size++; // увеличиваем счетчик
    }

    @Override
    public String get(String lastName) {
        if (size == 0) {
            System.out.println("Телефонный справочник пока пустой, сначала добавьте записи");
            return null;
        }

        // ищем
        if(!map.containsKey(lastName)) {
            return "Запись с фамилией " + "\"" +lastName + "\"" + " отсутвует.";
        } else {
            StringBuilder sb = new StringBuilder();
            for(String s : map.get(lastName)) {
                sb.append(s);
                sb.append("\n");
            }
            return sb.toString();
        }
    }

    @Override
    public void printAll() {
        System.out.println("\n--- Вся книга ---");
        map.forEach((lastName, list) -> {
            System.out.println(lastName + ": ");
            list.forEach((tel) -> System.out.println(tel));
        });
        System.out.println("----------------\n");
    }

    @Override
    public Boolean checkEntry(String lastName) {
        return map.containsKey(lastName);
    }

    @Override
    public int getSize() {
        return size;
    }
}
