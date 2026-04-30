package com.student;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sr = new Scanner(System.in);
        StudentManager manager = new StudentManager();


        while (true) {
            System.out.println("1.to add the new student");
            System.out.println("2.to search student in the list");
            System.out.println("3.to display all student");
            System.out.println("4.to remove the student from the list");
            System.out.println("5.to update the detail of the student");
            System.out.println("6.to exit");

            System.out.println("enter your choice");
            int choice;
            try{
                choice = sr.nextInt();
            }catch (Exception e){
                System.out.println("invalid input! enter a number");
                sr.nextLine();
                continue;
            }


            switch (choice){
                case 1:
                    System.out.println("enter your id");
                    int id;
                    try{
                        id = sr.nextInt();
                        sr.nextLine();
                    }catch (Exception e){
                        System.out.println("enter the valid id");
                        sr.nextLine();
                        continue;
                    }

                    System.out.println("enter your name:");
                    String name = sr.nextLine();

                    System.out.println("enter your course:");
                    String course = sr.nextLine();

                    int age;
                    while(true){
                        try{
                            System.out.println("enter age ");
                            age = sr.nextInt();

                            if(age<=0){
                                System.out.println("age must be positive ");
                                continue;
                            }
                            break;
                        }catch(Exception e){
                            System.out.println("invalid age!!");
                            sr.nextLine();
                        }
                    }
                    Student s1 = new Student(id,name,course,age);
                    manager.addStudent(s1);

                    System.out.println("the student added sucessfully!!!!");
                    break;

                case 2:
                    System.out.println("enter the id of the student to search :");
                    int ID = sr.nextInt();
                    Student found = manager.searchStudent(ID);

                    if(found != null){
                        System.out.println(found);
                    }else{
                        System.out.println("the student not found");
                    }
                    break;
                case 3:
                    System.out.println("list of all the student");
                    manager.displayStudent();
                    break;

                case 4:
                    System.out.println("enter the id of the student you want to remove :");
                    int studentid = sr.nextInt();
                    boolean removed = manager.removeStudent(studentid);
                    if(removed) {
                        System.out.println("student removed sucessfully!!");
                    }
                    else{
                        System.out.println("student not found");
                    }
                    break;

                case 5:
                    System.out.println("enter the id of the student you want to update :");
                    int search = sr.nextInt();
                    sr.nextLine();
                    Student s = manager.searchStudent(search);

                    if(s!=null) {

                        System.out.println("enter new name ");
                        String newname = sr.nextLine();

                        System.out.println("enter new course ");
                        String newcourse = sr.nextLine();

                        int newage;
                        while(true){
                            try{
                                System.out.println("enter age ");
                                newage = sr.nextInt();

                                if(newage<=0){
                                    System.out.println("age must be positive ");
                                    continue;
                                }
                                break;
                            }catch(Exception e){
                                System.out.println("invalid age!!");
                                sr.nextLine();
                            }
                        }


                        s.setName(newname);
                        s.setCourse(newcourse);
                        s.setAge(newage);

                    }else{
                        System.out.println("student not found!");
                    }
                    break;

                case 6:
                    System.out.println("exiting");
                    sr.close();
                    return;

                default:
                    System.out.println("invalid choice!!!");


            }
        }

    }
}
