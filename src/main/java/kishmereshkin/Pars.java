package kishmereshkin;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Pars {
    /*static void parsBerthDay(String berthDay) {
        System.out.println("Введите дату рождения в виде ДД.ММ");
        //Scanner scanner = new Scanner(System.in);
        berthDay.replace(',','.');
        //String berthDay1 = scanner.nextLine().replace(',','.');
        String znak = Znak.znak(berthDay);
        String src = WhenPredictionAndSrc.predictionPuth(znak);
        Document document = Connect.connect(src);
        System.out.println(Main.pars(document));

        System.out.println("Ваш знак зодиака: " + znak);
        System.out.println(" Ваше предсказание: " + PredictionОutput.predection());
    }*/
    public static String pars(Document doc){
        //doc = Jsoup.parse(html);
        String text = "";
        // Нахожу все <p> с нужным стилем
        Elements paragraphs = doc.select("p[style=margin-bottom:11px]");
        if(paragraphs.isEmpty()){
            paragraphs = doc.select("main p");
        }

        if(paragraphs.isEmpty()){
            paragraphs = doc.select("p");
        }
        ArrayList strList = new ArrayList<>();
        ArrayList list =new ArrayList();
        // Извлекаю и вывожу текст
        for (Element p : paragraphs) {
            text = p.text().trim();
            list.add(text);
            System.out.println(text);
            //System.out.println(); // пустая строка между абзацами
        }
        String text1 = "";
        for (Object l : list){
            text1 = text1+l;
        }
        String[] str;
        String textFinal = "";
        str = text1.split("\\.");
        for(int i = 0;i!=str.length;i++){
            String str1 = str[i].trim();
            //str1.strip();
            textFinal = textFinal + str1 + "\n";
        }
        System.out.println(textFinal);
        if(textFinal.isEmpty()){
            return "Не удалось найти текст гороскопа";
        }
        return textFinal;
    }
    public static String parsNum(Document doc){
        Element element = doc.selectFirst("div.content-wrapper");
        if(element == null){
            return "Ошибка поиска";
        }
        Elements par = element.select("p");
        String w = "";
        for (Element e:par){
            String text = e.text().trim();
            if(text.isEmpty()||text.contains(".img")||text.length()<10){
                continue;
            }
            w = w + text +"\n";
        }
        return w;
    }

}
