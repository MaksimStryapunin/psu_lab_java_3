package ru.stryapunin.tasks;

public class task1_5 implements sub_task {

    private Pistol pistol;

    public static class Pistol {
        private final int max;
        private int bullets;

        public Pistol(int max) {
            this.max = max;
            this.bullets = 0;
        }

        public int getMax() {
            return max;
        }

        public int getBullets() {
            return bullets;
        }

        public void setBullets(int bullets) {
            if (bullets < 0)
                throw new IllegalArgumentException("Патронов не может быть меньше нуля!");
            if (bullets > max)
                throw new IllegalArgumentException("Патронов не может быть больше вместимости!");
            this.bullets = bullets;
        }

        public boolean isCharge() {
            return bullets > 0;
        }

        public void shoot() {
            if (bullets > 0) {
                System.out.println("Бах!");
                bullets--;
            } else System.out.println("Клац!");
        }

        public int reload(int count) {
            if (count < 0)
                throw new IllegalArgumentException("Отрицательного числа патронов быть не может");
            int temp = bullets + count;
            if (temp > max) {
                bullets = max;
                return temp - max;
            } else {
                bullets += count;
                return 0;
            }
        }

        public int discharge() {
            int temp = bullets;
            bullets = 0;
            return temp;
        }

        @Override
        public String toString() {
            return "Пистолет: пуль " + getBullets() + ", максимум " + getMax();
        }
    }

    @Override
    public void show_task() {
        task1_5.Pistol pistol = new task1_5.Pistol(7);
        pistol.reload(3);
        for (int i = 0; i < 5; i++) pistol.shoot();
        pistol.reload(8);
        for (int i = 0; i < 2; i++) pistol.shoot();
        pistol.discharge();
        pistol.shoot();
    }

    @Override
    public void add_new() {
        while (true) {
            System.out.print("'n' — новый. '1' — сколько сейчас заряжено патронов. '2' — заряжен он или разряжен. '3' — перезарядка. '4' — разрядить. 'Enter' — выстрел. 'q' — назад\n:");
            String choice = sub_task.scanner.nextLine().trim().toLowerCase();
            switch (choice) {
                case "n": {
                    int max_bullets = sub_task.valid.readInt("Максимум патронов");
                    int bullets = sub_task.valid.readInt("Кол-во патронов");
                    if (bullets < 0) {
                        System.err.println("Патронов не может быть меньше нуля!");
                        break;
                    }
                    if (bullets > max_bullets) {
                        System.err.println("Патронов не может быть больше вместимости!");
                        break;
                    }
                    Pistol created = new Pistol(max_bullets);
                    created.setBullets(bullets);
                    this.pistol = created;
                    System.out.println("Готов: " + this.pistol);
                    break;
                }
                case "1":
                    if (pistol == null) {
                        System.err.println("Сначала создайте пистолет: 'n'");
                        break;
                    }
                    System.out.println("сейчас - " + this.pistol.getBullets() + " патронов");
                    break;
                case "2":
                    if (pistol == null) {
                        System.err.println("Сначала создайте пистолет: 'n'");
                        break;
                    }
                    System.out.println(this.pistol.isCharge() ? "Заряжен" : "Разряжен");
                    break;
                case "3":
                    if (pistol == null) {
                        System.err.println("Сначала создайте пистолет: 'n'");
                        break;
                    }
                    int r_bullets = sub_task.valid.readInt("Сколько перезарядить");
                    if (r_bullets < 0) {
                        System.err.println("Отрицательного числа патронов быть не может");
                        break;
                    }
                    int extra = this.pistol.reload(r_bullets);
                    if (extra > 0) System.out.println("Лишние возвращены: " + extra);
                    break;
                case "4":
                    if (pistol == null) {
                        System.err.println("Сначала создайте пистолет: 'n'");
                        break;
                    }
                    System.out.println("Возвращено: " + this.pistol.discharge());
                    break;
                case "":
                    if (pistol == null) {
                        System.err.println("Сначала создайте пистолет: 'n'");
                        break;
                    }
                    pistol.shoot();
                    break;
                case "q":
                case "quit":
                case "exit":
                    return;
                default:
                    System.err.println("Неизвестный пункт: " + choice);
            }
        }
    }
}
//Перезарядка Пистолета. Измените сущность Пистолет из задачи 2.5.1.
// Модификация предполагает внесение следующих дополнительных требований: • Имеет максимальное количество патронов
// . Максимальное количество устанавливается во время создания пистолета и не может быть изменено позднее.
// У пистолета можно узнать, какое максимальное количество он вмещает. • Может быть перезаряжен.
// Для перезарядки необходимо передать пистолету число, которое будет означать количество заряжаемых патронов.
// Если передано отрицательное число, необходимо выбросить ошибку, объясняющую, что отрицательного числа патронов
// быть не может. Если передано слишком большое число патронов – необходимо лишние вернуть. • Может быть разряжен.
// Это приводит к обнулению патронов в пистолете и возврате нужного числа пользователю. • Можно узнать сколько
// сейчас заряжено патронов. • Можно узнать заряжен он или разряжен. Создайте пистолет вместимостью 7, зарядите
// три патрона, выстрелите из него пять раз, затем зарядите в него 8 патронов, выстрелите еще 2 раза, разрядите
// его, сделайте контрольный выстрел. Если все выполнено верно, то должно быть выведено: Бах! Бах! Бах! Клац!
// Клац! Бах! Бах! Клац!