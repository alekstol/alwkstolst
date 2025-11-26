package org.example;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите k: ");
        long k = scanner.nextLong();
        System.out.println(findfigure(k));
    }
    public static int findfigure(long k) {
        long length = 1;
        long first = 1;
        long count = 9;
        while (k > length * count) {
            k -= length * count;
            length++;
            first *= 10;
            count *= 10;
        }
        long number = first + (k - 1) / length;
        long pos = (k - 1) % length;
        long rightfigure = length - 1 - pos;
        while (rightfigure > 0) {
            number /= 10;
            rightfigure--;
        }
        return (int)(number % 10);
    }
}