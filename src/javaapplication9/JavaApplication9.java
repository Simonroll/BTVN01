/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication9;
import java.util.Scanner;
/**
 *
 * @author Sus
 */
public class JavaApplication9 {
 public static class Product {
        String id;
        String name;
        double price;
        double discount;
     
        public Product(String id, String name, double price, double discount) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.discount = discount;
        }
        
        public double getFinalPrice() {
            return price - (price * discount / 100);
        }
        
        public void displayInfo() {
            System.out.printf("--- Thông tin sản phẩm --- Mã: %s Tên: %s Giá gốc: %.0f Giảm giá: %.0f%% Giá sau giảm: %.0f ",
                    id, name, price, discount, getFinalPrice());
        }
        
        public static void storeInfo() {
            System.out.print("Cửa hàng FunnyCode – FPT University");
        }
    }
    
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhập mã sản phẩm: ");
            String id = sc.nextLine();
            
            System.out.print("Nhập tên sản phẩm: ");
            String name = sc.nextLine();
            
            System.out.print("Nhập giá gốc: ");
            double price = sc.nextDouble();
            
            System.out.print("Nhập % giảm giá: ");
            double discount = sc.nextDouble();
            
            Product p = new Product(id, name, price, discount);
            p.displayInfo();
            Product.storeInfo();
        }
    }
}