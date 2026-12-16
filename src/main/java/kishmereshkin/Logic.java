package kishmereshkin;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import org.jsoup.nodes.Document;

import java.io.InputStream;


public class Logic {
    @FXML//Зависимости FXML
    private TextField textFuild;
    @FXML
    private Button okButton;
    @FXML
    private Button exit;
    @FXML
    private MenuButton menuButton1;
    @FXML
    private TextArea textArea;
    @FXML
    private MenuItem menuItemTomorrow;
    @FXML
    private MenuItem menuItemToday;
    @FXML
    private MenuItem menuItemYesterday;
    @FXML
    private MenuItem menuItemMonth;
    @FXML
    private  MenuItem menuItemWeek;
    @FXML
    private MenuItem menuItemYear;
    @FXML
    private MenuItem horoscopNum;
    @FXML
    private MenuButton menuButton2;
    @FXML
    private MenuItem horoscopDr;
    private String now = "Сегодня"; //Стандартная настройка
    private String textFieldString = "11.6.2011"; //Стандартная настройка
    private String numStandart = "4";
    private String menuL = "";
    private RandomPrediction RandomPrediction = new RandomPrediction();
    ErrorWindowClass errorWindowClass = new ErrorWindowClass();

    @FXML
public void intialize(){
        textArea.setText("Работа начата. Контроллер загружен");
        InputStream is1 = getClass().getResourceAsStream("kishmereshkin/Предсказния.txt");
        if(is1 == null){
            System.err.println("Файл не найден");
        }
}

@FXML
    public String menuWhenSelection(ActionEvent event){//Меню выбора (Когда сделать предсказание)
    System.out.println("Вызван Объект " + this.hashCode());
        MenuItem handleButton = (MenuItem) event.getSource();
        String itemText = handleButton.getText();
        switch (itemText){
            case "Вчера":
                    this.now = "Вчера";
                    menuButton1.setText(this.now);
                    break;
            case "Сегодня":
                this.now = "Сегодня";
                menuButton1.setText(this.now);
                break;
            case "Завтра":
                this.now = "Завтра";
                menuButton1.setText(this.now);
                break;
            case "Месяц":
                this.now = "Месяц";
                menuButton1.setText(this.now);
                break;
            case "Год":
                this.now = "Год";
                menuButton1.setText(this.now);
                break;
            default:
                textArea.appendText("Ошибка установите дату");
        }
    System.out.println(now);
        return this.now;
    }
    @FXML
    public String getAreaText(ActionEvent event){//Получаю текст из поля ввода
        if(!(textArea == null)){
            textFieldString = textFuild.getText();
            return textFieldString;
        }
        return "0";
    }
    @FXML
    public String menu2(ActionEvent event){
        MenuItem menu = (MenuItem) event.getSource();
        String menuItem =menu.getText();
        switch (menuItem) {
            case "Гороскоп по цифре":
                menuButton2.setText("Гороскоп по цифре");
                textArea.appendText("Введите число своего рождения от 1 до 31" + "\n");
                this.menuL = "Гороскоп по цифре";
                break;
            case "Гороскоп по дате рождения":
                menuButton2.setText("Гороскоп по дате рождения");
                textArea.appendText("Введите дату рождения типа 14.07.2009" + "\n");
                this.menuL = "Гороскоп по дате рождения";
                break;
            case "Рандомайзер предсказаний":
                menuButton2.setText("Рандомайзер предсказаний");
                textArea.appendText("После выбора этого режима вам остается только нажать кнопку подтвердить" +"\n");
                this.menuL = "Рандомайзер предсказаний";
        }
        return this.menuL;
    }

    @FXML
    public void handelOk(ActionEvent event){ //Кнопка подтверждения
        if (textFieldString.isEmpty() || textFieldString == null){
            return;
        }
        switch (menuL){
            case "Гороскоп по цифре":
                textArea.appendText("==============Гороскоп по числу============== \n\n");
                if(textFieldString == null){
                    textArea.appendText("Введите число!!!!! И после ввода нажмите Enter");
                    break;
                }
                if (!(textFieldString == null))
                {
                Document doc = horoscopNum(textFieldString);
                textArea.appendText(Pars.parsNum(doc) + "\n");
                break;
                }
            case "Гороскоп по дате рождения":
                textArea.appendText("==========Гороскоп по дате рождения========== \n\n");
                textArea.appendText(getPrediction(textFieldString,now) + "\n");
                break;
            case "Рандомайзер предсказаний":
                textArea.appendText("==========Рандомайзер  предсказаний========== \n\n");
                textArea.appendText(RandomPrediction.getRandom());
        }
    }
    @FXML
    public void exitButton(ActionEvent event){ //Кнопка выхода
        Platform.exit();
        //System.exit(0);
        errorWindowClass.showErrorAlert("Ошибка выхода","Повреждение структуры кода","Проверьте контроллер 1");
    }

    public String getPrediction(String dr,String period){//Получаю предсказание из логики
        try {
            String znak = Znak.znak(dr);
            String src = WhenPredictionAndSrc.predictionPuth(znak,period);
            String connect = Pars.pars(Connect.connect(src));
            return connect;//отправляю готовое предсказание
        }
        catch (RuntimeException e){
            textArea.appendText("Не верная дата. Введена дата: " + dr);

        }
        return null;
    }
    @FXML
    public Document horoscopNum(String number){
        menuButton2.setText("Гороскоп по цифре");
        try{
            number.strip();
            int num = Integer.parseInt(number);
            Document otvet = Connect.connectNumHoroscop(WhenPredictionAndSrc.predictionNumberPuth(number));
            return otvet;
        } catch (Exception e) {
            textArea.appendText("Введите число в предела дня месяца. ");

        }
        return null;
    }
    @FXML
    public void clearButton(ActionEvent event){
        textArea.setText("Очистка успешна" + "\n");
    }


}
