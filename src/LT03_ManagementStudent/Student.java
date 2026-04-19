package LT03_ManagementStudent;

import java.util.Scanner;

public class Student {
    public int id;
    public String fullName;
    public int age;
    public double gpa;

    public static int count = 0;

    final double MIN_GPA = 0.0;
    final double MAX_GPA = 4.0;

    public Student()
    {

    }

    public Student(int id, String fullName, int age, double gpa)
    {
        this();
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gpa = gpa;
        count++;
    }

    public void printInfo()
    {
        System.out.println("Student ID: " + id + " Name: " + fullName + " Age: " + age + " GPA: " + gpa);
    }


    public static int getCount()
    {
        return count;
    }
}
