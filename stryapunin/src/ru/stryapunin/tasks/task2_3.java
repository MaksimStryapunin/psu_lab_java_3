package ru.stryapunin.tasks;

import java.util.HashSet;
import java.util.Set;

public class task2_3 implements sub_task {

    private final TelephoneDirectory telephonedirectory = new TelephoneDirectory();

    public static class TelephoneDirectory {

        Phone_Name phone_name;

        protected static class Phone_Name {
            private String phone;
            private String name;

            protected Phone_Name(String phone, String name) {
                this.phone = phone;
                this.name = name;
            }

            public String getPhone() {
                return phone;
            }

            public String getName() {
                return name;
            }

            public void setPhone(String phone) {
                this.phone = phone;
            }

            public void setName(String name) {
                this.name = name;
            }

            @Override
            public String toString() {
                return phone + " - " + name;
            }
        }

        private final Set<Phone_Name> ContactList = new HashSet<Phone_Name>(){};

        public Set<Phone_Name> TelephoneDirectory(Phone_Name pair) {
            this.ContactList.add(pair);
            return ContactList;
        }

        public void add(String phone, String name) {
            phone_name.setPhone(phone);
            phone_name.setName(name);
        }

        public void delete(String name) {
            ContactList.remove(new Phone_Name(name, phone_name.getPhone()));
        }

        public String getContactList() {
            return ContactList.toString();
        }

        public String getPhone(String name) {
            return phone_name.getPhone();
        }
        public void setPhone(String phone) {}

        public String getPhoneList() {
            return phone_name.getName();
        }

        public String getNameList() {
            return  phone_name.getName();
        }

        public boolean isExists(String phone, String name) {
            return ContactList.contains(new Phone_Name(name, phone_name.getPhone()));
        }

        public boolean isExistsName(String name) {
            return ContactList.contains(new Phone_Name(name, phone_name.getPhone()));
        }
        public boolean isExistsPhone(String phone) {
            return ContactList.contains(new Phone_Name(phone, phone_name.getPhone()));
        }

        public int  size() {
            return ContactList.size();
        }

        @Override
        public String toString() {
            return phone_name.toString();
        }
    }

    @Override
    public void show_task() {
        System.out.println("Создание через конструктор ->");
        telephonedirectory.add("89002225690", "Максим");
        System.out.println("Создание через конструктор ->");

    }

    public void add_new() {
        while (true) {
            System.out.print("'n' — добавить контакт. '1' — сколько контактов. '2' — список. '3' — телефон по имени. '4' — удалить. '5' — проверка имени/телефона. '6' — имена по префиксу. 'q' — назад");
            String choise = sub_task.scanner.nextLine().trim().toLowerCase();
            switch (choise) {
                case "n": {
                    String phone = sub_task.valid.readLine("Телефон");
                    String name = sub_task.valid.readLine("Имя");
                    if (telephonedirectory.isExists(phone, name)) {
                        System.out.println("Заменён");
                    } else System.out.println("Добавлен");
                    System.out.println(telephonedirectory);
                    break;
                }
                case "1":
                    System.out.println("контактов - " + telephonedirectory.size());
                    break;
                case "2":
                    if (telephonedirectory.size() == 0) {
                        System.out.println("Список пуст");
                    }
                    telephonedirectory.getContactList();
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
// телефон-строка, например “89003337788 - Вася”. Состояние сущности описывается набором пар “телефон – имя”, причем и
// телефон и имя являются строками. В целях упрощения задачи будем считать, что одному имени всегда соответствует один
// телефон, и один телефон соответствует одному имени. Инициализация сущности выполняется без аргументов. Поведение
// сущности описывают следующие действия: • Добавление новой пары “телефон – имя” (как два отдельных аргумента).
// Конкретное местоположение добавленной пары не важно. Если добавляемое имя уже есть в списке, то имеющийся телефон
// заменяется на новый, и затем старый телефон возвращается из метода. • Удаление значения. Для удаления необходимо
// указать имя удаляемого контакта, после чего удаляется вся пара. • Получение значений. Для получения необходимо
// указать имя контакта, тогда возвращается его телефон. • Может быть приведен к строке. Строка должна представлять
// собой полный перечень всех хранимых пар. • Можно проверить есть ли конкретный телефон или конкретное имя в списке.
// • Можно узнать текущее количество контактов. • Можно запросить в виде массива: o Все пары o Все телефоны o Все имена
// • Можно получить массив всех имен, указав часть названия (начиная с первого символа). Продемонстрируйте
// работоспособность решения на примерах.