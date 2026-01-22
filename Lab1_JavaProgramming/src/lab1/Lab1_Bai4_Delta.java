package lab1;

import java.util.Scanner;

public class Lab1_Bai4_Delta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap he so a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap he so b: ");
        double b = sc.nextDouble();

        System.out.print("Nhap he so c: ");
        double c = sc.nextDouble();

        double delta = b * b - 4 * a * c;

        System.out.println("Delta = " + delta);

        if (delta >= 0) {
            System.out.println("Can delta = " + Math.sqrt(delta));
        } else {
            System.out.println("Delta < 0, khong co can delta trong tap so thuc");
        }

        sc.close();
    }
}


