package kishmereshkin;

import java.util.Scanner;

public class WhenPredictionAndSrc {
public static String predictionPuth(String znak,String whenPrediction) {
    ErrorWindowClass errorWindowClass = new ErrorWindowClass();
    String when = WhenPredictionAndSrc.when(whenPrediction);
    String src = "https://horo.mail.ru/prediction/";
    if (!when.equals("Неверный ввод")) {
        src = src+znak + "/" + when + "/";//Формирую ссылку для отправки на сайт
        return src;
    }
    else{
        errorWindowClass.showErrorAlert("Ошибка ввода","Ошибка ввода данных","Повторите попытку ввода");
        return "Ошибка";
    }
    }
public static String predictionNumberPuth(String number){
    String src = "https://www.predskazanie.ru/num_goroskop/" + number+"num.shtml";
    return src;
}
private static String when(String when){ //Узнаю и перевожу, когда сделать предсказание
    String whenPrediction = "";
    /*String yesterday = "Вчера";
    String now = "Сегодня";
    String tomorrow = "Завтра";
    String week = "Неделю";
    String month = "Месяц";
    String year = "Год";*/
    switch (when){
        case "Вчера":
            whenPrediction = "yesterday";
            break;
        case "Сегодня":
            whenPrediction = "today";
            break;
        case "Завтра":
            whenPrediction = "tomorrow";
            break;
        case "Неделю":
            whenPrediction = "week";
            break;
        case "Месяц":
            whenPrediction = "month";
            break;
        case "Год":
            whenPrediction = "year";
            break;
        default:
            System.out.println("Неверный ввод");
            return "Неверный ввод";



    }
    return whenPrediction;
}
}


