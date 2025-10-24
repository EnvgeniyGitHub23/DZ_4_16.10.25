import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class Telephones implements iTelephones {

    private int size;
    public HashMap<String, HashSet<String>> map;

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

        // если такой фамилии еще нет, то добавляем запись (и инициализируем list)
        if (!map.containsKey(lastName)) {
            map.put(lastName, new HashSet<String>());
            map.get(lastName).add(phone); // добавляем телефон
            System.out.println("Запись с фамилией: " + lastName + " успешно добавлена");
        } else {
            map.get(lastName).add(phone); // иначе просто добавляем второй телефон
            System.out.println("Человек с такой фамилией уже есть. Дополнительный телефон успешно добавлен");
        }

        size++;

    }

    @Override
    public String get(String lastName) {
        if (size == 0) {
            System.out.println("Телефонный справочник пока пустой, сначала добавьте записи");
        }
        return null;
    }

    @Override
    public Boolean checkEntry(String lastName) {
        return null;
    }

    @Override
    public int getSize() {
        return size;
    }
}
