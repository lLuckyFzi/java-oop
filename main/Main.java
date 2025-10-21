package main;

import modifier_file.Person;
// Cant use Person if the class is 'no modifiers'
// in design diagram if sign '+' mean public, '-' mean private, '#' mean public 

class Main {
    public static void main(String[] args) {
        Person p1 = new Person();

        p1.setName("Lucky");

        System.out.println(p1.getName());
    }    
}