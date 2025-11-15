/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.test;

import com.mycompany.test.controller.itemController;
import com.mycompany.test.servies.ItemService;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Test {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ItemService service = new ItemService();
        service.seedSampleData();
        itemController controller = new itemController(service, scanner);
        controller.start();
        scanner.close();
    }
}
