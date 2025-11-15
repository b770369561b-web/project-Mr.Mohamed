/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test.controller;

import com.mycompany.test.model.Item;
import com.mycompany.test.servies.ItemService;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class itemController {
    private final ItemService service;
    private final Scanner scanner;

    public itemController(ItemService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("اختر عملية: ");
            switch (choice) {
                case 1 -> doList();
                case 2 -> doAdd();
                case 3 -> doUpdate();
                case 4 -> doDelete();
                case 5 -> doFind();
                case 0 -> {
                    System.out.println("خروج. مع السلامة!");
                    running = false;
                }
                default -> System.out.println("خيار غير صالح، حاول مرة أخرى.");
            }
            System.out.println();
        }
    }

    private void showMenu() {
        System.out.println("=== نظام إدارة المخزون (Console) ===");
        System.out.println("1. عرض كل العناصر");
        System.out.println("2. إضافة عنصر");
        System.out.println("3. تعديل عنصر");
        System.out.println("4. حذف عنصر");
        System.out.println("5. بحث عن عنصر بالرقم");
        System.out.println("0. خروج");
    }

    private void doList() {
        List<Item> items = service.listItems();
        if (items.isEmpty()) {
            System.out.println("لا توجد عناصر في المخزون.");
        } else {
            items.forEach(System.out::println);
        }
    }

    private void doAdd() {
        String name = readLine("اسم العنصر: ");
        int qty = readInt("الكمية: ");
        double price = readDouble("السعر: ");
        Item it = service.addItem(name, qty, price);
        System.out.println("تمت الإضافة: " + it);
    }

    private void doUpdate() {
        int id = readInt("ادخل رقم العنصر للتعديل: ");
        String name = readLine("الاسم الجديد: ");
        int qty = readInt("الكمية الجديدة: ");
        double price = readDouble("السعر الجديد: ");
        boolean ok = service.updateItem(id, name, qty, price);
        System.out.println(ok ? "تم التعديل بنجاح." : "لم أجد عنصر بالرقم المدخل.");
    }

    private void doDelete() {
        int id = readInt("ادخل رقم العنصر للحذف: ");
        boolean ok = service.deleteItem(id);
        System.out.println(ok ? "تم الحذف." : "لم أجد عنصر بالرقم المدخل.");
    }

    private void doFind() {
        int id = readInt("ادخل رقم العنصر للبحث: ");
        service.findById(id).ifPresentOrElse(
                item -> System.out.println("تم العثور: " + item),
                () -> System.out.println("لا يوجد عنصر بالرقم: " + id)
        );
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("الرجاء إدخال رقم صحيح.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("الرجاء إدخال رقم عشري صحيح (مثال: 12.5).");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
