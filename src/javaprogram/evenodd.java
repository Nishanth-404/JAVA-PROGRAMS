package javaprogram;

import java.util.Scanner;

public class evenodd {
          public static void EvenOdd() {
        	  Scanner sc = new Scanner (System.in);
        	  int n= sc.nextInt();
        	  if(n%2==0) {
        		  System.out.println("leap y");
        	  }else {
        		  System.out.println("not leap y");
        	  }
          }
          public static void findleap() {
        	  Scanner sc = new Scanner (System.in);
        	  int n= sc.nextInt();
        	  if(n%4==0) {
        		  System.out.println("leap y");
        	  }else {
        		  System.out.println("not leap y");
        	  }
          }
	public static void main(String[] args) {
                  EvenOdd();		
                  findleap();
	}

}
