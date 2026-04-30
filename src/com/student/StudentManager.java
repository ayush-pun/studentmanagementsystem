package com.student;

import java.util.ArrayList;

class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    //to add the new student
    void addStudent(Student s){
        students.add(s);
    }

    //to search the student with id
    public Student searchStudent(int id){
        int size = students.size();
        for(int i = 0; i < size; i++){
            Student s = students.get(i);

            if (s.getId() == id){
                return s;
            }
        }
        return null;
    }

    //to remove the student with id
    public  boolean removeStudent(int id){
        int size = students.size();
        for(int i=0; i<size;i++){
            Student s = students.get(i);
            if(s.getId() == id){
                students.remove(s);
                return true;
            }
        }
        return false; //not found
    }

    public void displayStudent(){
        int size = students.size();
        for(int i = 0; i < size; i++){
            System.out.println(students.get(i));
        }
    }


}
