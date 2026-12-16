
package kishmereshkin;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RandomPrediction {
    public RandomPrediction(){
        predection();
    }

    private List<String> predictionList = new ArrayList<>();
    private List<String> predList;
    private static final String src = "/kishmereshkin/Предсказния.txt";

    private void predection(){
        String prediction = "";

        try {

            String[] paths = {
                    "/kishmereshkin/predictions.txt",
                    "/kishmereshkin/Предсказния.txt",
                    "/predictions.txt"
            };
           InputStream is1 = null;
           String usedPath;
           for(String p:paths){
               System.out.println("Попитка через " + p);
               is1 = getClass().getResourceAsStream(p);
               if(is1 != null){
                   usedPath = p;
                   System.out.println("Путь найден " + usedPath);
                   break;
               }
           }
           if (is1 == null){
               System.out.println("Попытка через ClassLoader");
               is1 = Thread.currentThread()
                       .getContextClassLoader()
                       .getResourceAsStream("/kishmereshkin/predictions.txt");
               if(is1 !=null){
                   System.out.println("Найдено через Loader");
               }
           }
           if(is1 == null){
               System.out.println("Не найдено");
           }

           BufferedReader reader = new BufferedReader(new InputStreamReader(is1,StandardCharsets.UTF_8));
           is1.close();
           reader.close();
           Reader reader1 = new FileReader("/kishmereshkin/predictions.txt");
           BufferedReader buff = new BufferedReader(reader1);
           //predList = reader1.readAllLines();
           for (String s:predList){
               String r = s.strip();
               predictionList.add(r);
           }



            System.out.println("Состояние предсказаний " + predictionList.size());
        } catch (Exception e) {
            e.getMessage();
        }
    }
    public String getRandom(){
        if(predictionList.isEmpty()){
            return "Ошибка в загрузке файла проверьте файл";
        }
        Random random = new Random();
        return predictionList.get(random.nextInt(predictionList.size()));
    }
}
