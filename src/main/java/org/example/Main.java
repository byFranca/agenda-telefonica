package org.example;

import io.github.cdimascio.dotenv.Dotenv;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Dotenv dotenv = Dotenv.load();
        System.out.println("teste do .env");

        String url = dotenv.get("DB_URL");
        System.out.println("a url da env é: " + url);
    }
}
