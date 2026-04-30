package com.student;

class Student{
        int id;
        String name;
        String course;
        int age;

        Student(int id , String name, String course, int age)
        {
            this.id = id;
            this.name = name;
            this.course = course;
            this.age = age;
        }

        //setter methods
        public void setName(String name){
            this.name = name;
        }

        public void setAge(int age){
            this.age = age;
        }

        public void setCourse(String course){
            this.course = course;
        }


        //getter methods
        public int getId(){
            return id;
        }


        public String toString(){
            return id +" "+name+" "+age+" "+course;
        }

}