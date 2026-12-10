package controlstatemenet;
//Java Program to demonstrate the use of If else-if ladder.
//It is a program of grading system for fail, D grade, C grade, B grade, A grade and A+.
public class gradesystem {
    static void main(String[] args) {
        int marks = 90;

        if(marks < 40){
            System.out.println("marks are less then 40, It is fail");
        } else if (marks >= 40 && marks < 50) {
            System.out.println("F grade poor performance");
        } else if (marks >= 50 && marks <60) {
            System.out.println("E grade more performance");
        }else if (marks >= 60 && marks < 70) {
            System.out.println("D grade  and Average performance");
        }else if (marks >= 70 && marks < 80) {
            System.out.println(" C grade and Good performance");
        } else if (marks>= 80 && marks < 90) {
            System.out.println(" B grade and Very good performance");
        }else if (marks >= 90 && marks < 100) {
            System.out.println("A grade and Excellent Performance");
        }
    }
}
