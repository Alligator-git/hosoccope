package kishmereshkin;

public class Znak {
    public static String znak(String burthDay){
        try {
            String zodiak = "";
            String berth = burthDay;
            String[] ber = berth.split("\\.");
            int day = Integer.parseInt(ber[0]);
            int month = Integer.parseInt(ber[1]);
            System.out.println(day);
            System.out.println(month);
            if(!(day >=32 || month>12)) {
                switch (month) {
                    case 1://Январь
                        if (day <= 20) {
                            zodiak = "capricorn";//козерог
                        }
                        if (day >= 21) {
                            zodiak = "aquarius";//Водолей
                        }
                        break;

                    case 2://Февраль
                        if (day <= 19) {
                            zodiak = "aquarius";//Водолей
                        }
                        if (day >= 20) {
                            zodiak = "pisces";//Рыбы
                        }
                        break;

                    case 3://Март
                        if (day >= 21) {
                            zodiak = "pisces";//Рыбы
                        }
                        if (day >= 21) {
                            zodiak = "aries";//Овен
                        }
                        break;

                    case 4://Апрель
                        if (day <= 20) {
                            zodiak = "aries";//Овен
                        }
                        if (day >= 21) {
                            zodiak = "taurus";//Телец
                        }
                        break;

                    case 5://Май
                        if (day <= 20) {
                            zodiak = "taurus";//Телец
                        }
                        if (day >= 21) {
                            zodiak = "gemini";//Близнецы
                        }
                        break;

                    case 6://Июнь
                        if (day <= 21) {
                            zodiak = "gemini";//Близнецы
                        }
                        if (day >= 22) {
                            zodiak = "cancer";//Рак
                        }
                        break;

                    case 7://Июль
                        if (day <= 22) {
                            zodiak = "cancer";//Рак
                        }
                        if (day >= 23) {
                            zodiak = "leo";//Лев
                        }
                        break;

                    case 8://Август
                        if (day <= 22) {
                            zodiak = "leo";//Лев
                        }
                        if (day >= 23) {
                            zodiak = "virgo";//Дева
                        }
                        break;

                    case 9://Сентябрь
                        if (day <= 23) {
                            zodiak = "virgo";//Дева
                        }
                        if (day >= 24) {
                            zodiak = "libra";//Весы
                        }
                        break;

                    case 10://Октябрь
                        if (day <= 23) {
                            zodiak = "libra";//Весы
                        }
                        if (day >= 24) {
                            zodiak = "scorpio";//Скорпион
                        }
                        break;

                    case 11://Ноябрь
                        if (day <= 22) {
                            zodiak = "scorpio";//Скорпион
                        }
                        if (day >= 23) {
                            zodiak = "sagittarius";//Стрелец
                        }
                        break;

                    case 12://Декабрь
                        if (day <= 22) {
                            zodiak = "sagittarius";//Стрелец
                        }
                        if (day >= 23) {
                            zodiak = "capricorn";//Козерог
                        }
                        break;
                }
            }
            else throw new RuntimeException("Не верная дата");

            return zodiak;
        } catch (Exception e) {
            return "Неверна введена дата";
        }

        }

}
