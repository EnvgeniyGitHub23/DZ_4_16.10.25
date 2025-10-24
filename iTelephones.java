public interface iTelephones {

    void add(String lastName, String phone); // добавляет запись: Фамилия - телефон
    String get(String lastName); // получаем телефон по фамилии
    void printAll(); // вывод в консоль всей книги

    Boolean checkEntry(String lastName); // проверяем записан ли уже такой человек в телефонной книге

    int getSize(); // узнаем количество записей в телефонной книге
}
