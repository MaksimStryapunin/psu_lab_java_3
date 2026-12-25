package ru.stryapunin.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class task1_7 implements sub_task {
    private final List<Name> names = new ArrayList<>();

    public static class Name {
        private final String secondName;
        private final String firstName;
        private final String fatherName;

        public Name(String secondName, String firstName, String fatherName) {
            String second = null;
            String first = null;
            String father = null;
            if (secondName != null && !secondName.isEmpty()) {
                second = secondName;
            } if (firstName != null && !firstName.isEmpty()) {
                first = firstName;
            } if (fatherName != null && !fatherName.isEmpty()) {
                father = fatherName;
            } if (second == null && first == null && father == null) {
                throw new NullPointerException("Имя должно содержать хотя бы одно непустое поле"); }
            this.secondName = second;
            this.firstName = first;
            this.fatherName = father;
        }

        public Name(String firstName, String secondName) {
            this(secondName, firstName, null);
        }

        public Name(String firstName) {
            this(null, firstName, null);
        }

        public String getSecondName() { return secondName; }
        public String getFirstName() { return firstName; }
        public String getFatherName() { return fatherName; }

        @Override
        public String toString() {
            StringBuilder temp = new StringBuilder();
            if (secondName != null) { temp.append(secondName).append(" ");
            } if (firstName != null) { temp.append(firstName);
            } if (fatherName != null) { if (!temp.isEmpty()) { temp.append(" ");
            } temp.append(fatherName); } return temp.toString().trim();
        }
    }

    private void printList() {
        for (Name n : names) {
            System.out.println(n);
        }
    }

    @Override
    public void show_task() {
        names.clear();
        names.add(new Name("Клеопатра"));
        names.add(new Name("Пушкин", "Александр", "Сергеевич"));
        names.add(new Name("Владимир", "Маяковский"));
        printList();
    }

    @Override
    public void add_new() {
        System.out.print("Фамилия: ");
        String secondName = sub_task.scanner.nextLine().trim();
        System.out.print("Имя: ");
        String firstName = sub_task.scanner.nextLine().trim();
        System.out.print("Отчество: ");
        String fatherName = sub_task.scanner.nextLine().trim();
        if (secondName.isEmpty()) secondName = null;
        if (firstName.isEmpty()) firstName = null;
        if (fatherName.isEmpty()) fatherName = null;
        if (secondName == null && firstName == null && fatherName == null) {
            System.err.println("Все поля пустые");
            return;
        }
        Name temp = new Name(secondName, firstName, fatherName);
        names.add(temp);
        printList();
    }
}
//Непустые Имена. Измените сущность Имя из задачи 2.1.3. Гарантируйте, что: • Как минимум один параметр будет иметь не null
// значение и не пустую строку. • Имя неизменяемо. Продемонстрируйте работоспособность решения на примерах.