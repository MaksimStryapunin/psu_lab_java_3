package ru.stryapunin.tasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class task2_3 implements sub_task {

    private final TelephoneDirectory telephonedirectory = new TelephoneDirectory();

    public static class TelephoneDirectory {

        protected static class Phone_Name {
            private String phone;
            private String name;

            protected Phone_Name(String phone, String name) {
                this.phone = phone;
                this.name = name;
            }

            public String getPhone() { return phone; }
            public String getName() { return name; }

            public void setPhone(String phone) { this.phone = phone; }
            public void setName(String name) { this.name = name; }

            @Override
            public String toString() { return phone + " - " + name; }
        }

        private final Set<Phone_Name> ContactList = new HashSet<Phone_Name>() {};

        public Set<Phone_Name> TelephoneDirectory(Phone_Name pair) {
            add(pair.getPhone(), pair.getName());
            return ContactList;
        }

        public String add(String phone, String name) {
            String ExistedPhone = null;
            Phone_Name ExistedContact = null;
            for (Phone_Name i : ContactList) {
                if (i.getName().equals(name)) {
                    ExistedPhone = i.getPhone();
                    ExistedContact = i;
                } else if (i.getPhone().equals(phone)) {
                    ExistedContact = i;
                }
            }
            if (ExistedContact != null) ContactList.remove(ExistedContact);
            ContactList.add(new Phone_Name(phone, name));
            return ExistedPhone;
        }

        public void delete(String name) {
            Phone_Name ExistedContact = null;
            for (Phone_Name i : ContactList) {
                if (i.getName().equals(name)) {
                    ExistedContact = i;
                    break;
                }
            }
            if (ExistedContact != null) ContactList.remove(ExistedContact);
        }

        public String[] getContactList() {
            String[] Contacts = new String[ContactList.size()];
            int j = 0;
            for (Phone_Name i : ContactList) {
                Contacts[j++] = i.toString();
            }
            return Contacts;
        }

        public String getPhone(String name) {
            for (Phone_Name i : ContactList) {
                if (i.getName().equals(name))
                    return i.getPhone();
            }
            return null;
        }

        public String[] getPhoneList() {
            String[] Contact_Phones = new String[ContactList.size()];
            int j = 0;
            for (Phone_Name i : ContactList) {
                Contact_Phones[j++] = i.getPhone();
            }
            return Contact_Phones;
        }

        public String[] getNameList() {
            String[] Contact_Names = new String[ContactList.size()];
            int j = 0;
            for (Phone_Name i : ContactList) {
                Contact_Names[j++] = i.getName();
            }
            return Contact_Names;
        }

        public boolean isExists(String phone, String name) {
            if (isExistsName(name)) return true;
            if (isExistsPhone(phone)) return true;
            return false;
        }

        public boolean isExistsName(String name) {
            for (Phone_Name i : ContactList) {
                if (i.getName().equals(name)) return true;
            }
            return false;
        }

        public boolean isExistsPhone(String phone) {
            for (Phone_Name i : ContactList) {
                if (i.getPhone().equals(phone)) return true;
            }
            return false;
        }

        public int size() {
            return ContactList.size();
        }

        public String[][] pairs() {
            String[][] Contacts = new String[ContactList.size()][];
            int j = 0;
            for (Phone_Name i : ContactList) {
                Contacts[j++] = new String[]{i.getPhone(), i.getName()};
            }
            return Contacts;
        }

        public String[] phones() {
            ArrayList<String> Contacts = new ArrayList<>();
            for (Phone_Name i : ContactList)
                Contacts.add(i.getPhone());
            return Contacts.toArray(new String[0]);
        }

        public String[] names() {
            ArrayList<String> Contacts = new ArrayList<>();
            for (Phone_Name i : ContactList)
                Contacts.add(i.getName());
            return Contacts.toArray(new String[0]);
        }

        public String[] namesByPrefix(String prefix) {
            ArrayList<String> Contacts = new ArrayList<>();
            for (Phone_Name i : ContactList) {
                if (i.getName().startsWith(prefix))
                    Contacts.add(i.getName());
            }
            return Contacts.toArray(new String[0]);
        }

        @Override
        public String toString() {
            StringBuilder b = new StringBuilder();
            for (Phone_Name c : ContactList) {
                b.append(c.toString()).append("\n");
            }
            return b.toString().trim();
        }
    }

    @Override
    public void show_task() {
        System.out.println("Добавление новой пары 89002225690 - Максим =>");
        telephonedirectory.add("89002225690", "Максим");
        System.out.println(telephonedirectory);
        System.out.println("Добавление новой пары 88005552515 - Матвей =>");
        telephonedirectory.add("88005552515", "Матвей");
        System.out.println(telephonedirectory);
        System.out.println("Добавление новой пары 55555531 - Рома =>");
        telephonedirectory.add("55555531", "Рома");
        System.out.println(telephonedirectory);
        System.out.println("Добавление пары имя которой уже есть в списке 88201111111 - Максим =>");
        String returned_phone = telephonedirectory.add("88201111111", "Максим");
        System.out.println("старый телефон: " + returned_phone);
        System.out.println(telephonedirectory);
        System.out.println("Удаление значения по имени Рома =>");
        telephonedirectory.delete("Рома");
        System.out.println(telephonedirectory);
        System.out.println("Получение значений по имени Максим =>");
        System.out.println("Телефон Максима: " + telephonedirectory.getPhone("Максим"));
        System.out.println("Проверка есть ли телефон 88201111111 =>");
        if(telephonedirectory.isExistsPhone("88201111111"))
            System.out.println("Есть");
        else System.out.println("Нету");
        System.out.println("Проверка есть ли Имя Рома =>");
        if(telephonedirectory.isExistsName("Рома"))
            System.out.println("Есть");
        else System.out.println("Нету");
        System.out.println("Проверка кол-во контактов =>");
        System.out.println("Контактов: " + telephonedirectory.size());
        System.out.println("Проверка запросить в виде массива =>");
        System.out.println("Все пары : " + Arrays.toString(telephonedirectory.getContactList()));
        System.out.println("Все телефоны: " + Arrays.toString(telephonedirectory.phones()));
        System.out.println("Все имена: " + Arrays.toString(telephonedirectory.names()));
        System.out.println("Проверка получения массива всех имен, указав часть названия =>");
        System.out.println("Имена по 'Ма': " + Arrays.toString(telephonedirectory.namesByPrefix("Ма")));
    }

    public void add_new() {
        while (true) {
            System.out.print("'n' - добавить контакт. '1' - сколько контактов. '2' - список. '3' - телефон по имени. '4' - удалить. '5' - проверка имени. '6' - проверка телифона. '7' - имена по префиксу. 'q' - назад\n:");
            String choise = sub_task.scanner.nextLine().trim().toLowerCase();
            switch (choise) {
                case "n": {
                    String phone = sub_task.valid.readLine("Телефон");
                    String name = sub_task.valid.readLine("Имя");
                    if (telephonedirectory.isExists(phone, name)) {
                        System.out.println("Заменён");
                    } else System.out.println("Добавлен");
                    telephonedirectory.add(phone, name);
                    System.out.println(telephonedirectory);
                    break;
                }
                case "1":
                    System.out.println("контактов - " + telephonedirectory.size());
                    break;
                case "2":
                    if (telephonedirectory.size() == 0) {
                        System.out.println("Список пуст");
                    } else {
                        System.out.println(Arrays.toString(telephonedirectory.getContactList()));
                    }
                    break;
                case "3": {
                    String name = sub_task.valid.readLine("Имя");
                    String phone = telephonedirectory.getPhone(name);
                    if (phone == null) {
                        System.out.println("Нет контакта");
                    } else {
                        System.out.println("Телефон: " + phone);
                    }
                    break;
                }
                case "4": {
                    String name = sub_task.valid.readLine("Имя");
                    if (!telephonedirectory.isExistsName(name)) {
                        System.out.println("Нет контакта");
                        break;
                    }
                    telephonedirectory.delete(name);
                    System.out.println("Удалено");
                    break;
                }
                case "5": {
                    String name = sub_task.valid.readLine("Имя");
                    if (telephonedirectory.isExistsName(name))
                        System.out.println("Существует");
                    else System.out.println("Не существует");
                    break;
                }
                case "6": {
                    String phone = sub_task.valid.readLine("Телефон");
                    if (telephonedirectory.isExistsPhone(phone))
                        System.out.println("Существует");
                    else System.out.println("Не существует");
                    break;
                }
                case "7": {
                    System.out.print("Начало имени: ");
                    String prefix = sub_task.scanner.nextLine().trim();
                    System.out.println("Имена: " + Arrays.toString(telephonedirectory.namesByPrefix(prefix)));
                    break;
                }
                case "q":
                case "quit":
                case "exit":
                    return;
                default:
                    System.err.println("Неизвестный пункт: " + choise);
            }
        }
    }
}
//Желтые страницы. Необходимо разработать сущность ТелефонныйСправочник, который будет использоваться для создания
// справочника со списком телефонов и имен, с целью поиска телефона по имени. Будем считать достаточным хранение пар
// телефон-строка, например “89003337788 - Вася”. Состояние сущности описывается набором пар «телефон – имя», причем и
// телефон и имя являются строками. В целях упрощения задачи будем считать, что одному имени всегда соответствует один
// телефон, и один телефон соответствует одному имени. Инициализация сущности выполняется без аргументов. Поведение
// сущности описывают следующие действия: • Добавление новой пары «телефон – имя» (как два отдельных аргумента).
// Конкретное местоположение добавленной пары не важно. Если добавляемое имя уже есть в списке, то имеющийся телефон
// заменяется на новый, и затем старый телефон возвращается из метода. • Удаление значения. Для удаления необходимо
// указать имя удаляемого контакта, после чего удаляется вся пара. • Получение значений. Для получения необходимо
// указать имя контакта, тогда возвращается его телефон. • Может быть приведен к строке. Строка должна представлять
// собой полный перечень всех хранимых пар. • Можно проверить есть ли конкретный телефон или конкретное имя в списке.
// • Можно узнать текущее количество контактов. • Можно запросить в виде массива: o Все пары o Все телефоны o Все имена
// • Можно получить массив всех имен, указав часть названия (начиная с первого символа). Продемонстрируйте
// работоспособность решения на примерах.