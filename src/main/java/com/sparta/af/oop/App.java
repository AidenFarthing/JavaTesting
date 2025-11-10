package com.sparta.af.oop;

public class App {
    public static void main(String[] args){
        Member m1 = new Member("Nish", "Mandal", 1999,5,15, "null");
        Member m2 = new Member("Ahmed", "Hamad", 2001,4,22, "null");

        System.out.println(m1.getFullName());
        System.out.println(m1.getMemberDays());
        System.out.println(m2.getFullName());
        System.out.println(m2.getMemberDays());

        m1.setLastName("Kumar");
        System.out.println(m1.getFullName());
    }
}
