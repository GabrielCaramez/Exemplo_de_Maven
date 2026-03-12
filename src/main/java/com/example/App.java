package com.example;

public class App {
    public static void main(String[] args) {
        String nome = args.length > 0 ? args[0] : "Maven";
        System.out.println("Olá, " + nome + "! Seu projeto Maven está funcionando.");
    }
}
