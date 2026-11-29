package io.github.debukharov.block03;

public class HttpStatus {
    public static void main(String[] args) {
        int statusCode = 400;
        int check = statusCode / 100;


        String type = switch (check) {
            case 3 -> "Редирект";
            case 4 -> "Ошибка клиента";
            case 5 -> "Ошибка сервера";
            default -> "Неизвестный код";
        };
        System.out.println(type);


//        if (check == 2) {
//            System.out.println("Успех");
//        } else if (check == 3) {
//            System.out.println("Редирект");
//        } else if (check == 4) {
//            System.out.println("Ошибка клиента");
//        } else if (check == 5) {
//            System.out.println("Ошибка сервера");
//        } else {
//            System.out.println("Неизвестный код");
//        }


    }

}
