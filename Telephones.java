import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class Telephones implements iTelephones{

    private int size;
    public HashMap<String, List<String>> map;

    public Telephones() { // в конструкторе инициализируем поля
        size = 0;
        map = new HashMap<String, List<String>>();
    }

    @Override
    public void add(String lastName, String phone) {
        // простые проверки на корректность данных
        if(lastName == null || lastName.trim().isEmpty()) {
            System.out.println("ОШИБКА: Не заполнена фамилия, запись не добавлена");
        }
        if(phone == null || phone.trim().isEmpty()) {
            System.out.println("ОШИБКА: Не заполнен телфон, запись не добавлена");
        }

        // если такой фамилии еще нет, то добавляем запись (и инициализируем list)
        if (!map.containsKey(lastName)) {
            map.put(lastName, new LinkedList<String>());
            System.out.println("Запись с фамилией: " + lastName + " успешно добавлена");
        }

    }

    @Override
    public String get(String lastName) {
        if(size == 0) {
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
