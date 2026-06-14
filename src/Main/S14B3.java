/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class S14B3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Account acc = new Account();
        Scanner sc = new Scanner(System.in);
        while (true) {            
            try {
                System.out.println("Nhap so tien muon rut");
                int am = Integer.parseInt(sc.nextLine());
                if(am <= 0){
                    throw new IllegalArgumentException("Phai nhap so lon 0");
                }else if(acc.getBalance()-am < 50000){
                    throw new IllegalArgumentException("So du tai khoan phai lon hon 50000");
                }else{
                acc.setBalance(am);
                System.out.println(acc.getBalance());}
            } catch (InputMismatchException e) {
                System.err.println("Chi duoc nhap so nguyen");
            }catch (IllegalArgumentException e) {
                    System.err.println(e.getMessage());
                }
        }
    }
    
}
