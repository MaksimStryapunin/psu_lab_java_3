package ru.stryapunin.tasks;

import ru.stryapunin.sup.inputvalidator;

import java.util.Scanner;

public interface sub_task {
    Scanner scanner = new Scanner(System.in);
    inputvalidator valid = new inputvalidator(scanner);

    default  void show_task() {}
    default  void add_new() {}
}
