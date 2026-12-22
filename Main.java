// step - номер текущего шага сценария (начинается с 0)
// errors - сколько раз пользователь ошибся за прохождение
// locations - названия локаций для каждого шага
// situations - описание ситуации на каждом шаге
// answers - варианты ответов (строки и столбцы соответствуют шагам и кнопкам)
// rightAnswer - индекс правильного ответа для каждого шага
// explanations - пояснения к ошибкам для каждого варианта
// locationLabel - надпись с текущей локацией в окне
// situationLabel - надпись с текстом ситуации в окне
// btn1, btn2, btn3 - три кнопки выбора действия
// frame - главное окно программы

import java.awt.FlowLayout; // правило раскладки элементов в окне по строкам
import java.awt.event.ActionEvent; // событие нажатия на кнопку
import java.awt.event.ActionListener; // обработчик клика по кнопке
import javax.swing.JButton; // кнопка выбора действия
import javax.swing.JFrame; // главное окно программы
import javax.swing.JLabel; // текстовая надпись на экране
import javax.swing.JOptionPane; // всплывающее окно с пояснением ошибки

public class Main {
    static int step = 0;
    static int errors = 0;

    // данные(ситуации, локации, ответы и тд и тп)
    static String[] locations = new String[2];
    static String[] situations = new String[2];
    static String[][] answers = new String[2][3];
    static int[] rightAnswer = new int[2];
    static String[][] explanations = new String[2][3];

    static JLabel locationLabel = new JLabel();
    static JLabel situationLabel = new JLabel();
    static JButton btn1 = new JButton();
    static JButton btn2 = new JButton();
    static JButton btn3 = new JButton();

    public static void main(String[] args) {
        locations[0] = "Спортзал";
        locations[1] = "Выход на улицу";

        situations[0] = "В коридоре дым, основной выход закрыт огнём. Что делаете?";
        situations[1] = "Класс выведен из здания. Что делаете дальше?";

        answers[0][0] = "Открыть запасной выход и вывести класс";
        answers[0][1] = "Бежать через дым к главному выходу";
        answers[0][2] = "Остаться ждать в зале";

        answers[1][0] = "Проверить всех учеников и отойти подальше";
        answers[1][1] = "Вернуться в зал за вещами";
        answers[1][2] = "Разойтись по домам сразу";

        rightAnswer[0] = 0;
        rightAnswer[1] = 0;

        explanations[0][0] = "";
        explanations[0][1] = "Дым токсичен, можно быстро потерять сознание.";
        explanations[0][2] = "В закрытом помещении опасно из-за дыма и огня.";

        explanations[1][0] = "";
        explanations[1][1] = "Возвращаться в горящее здание нельзя.";
        explanations[1][2] = "Сначала нужно убедиться, что все в безопасности.";

        // создаем окно и привязываем к нему кнопки
        JFrame frame = new JFrame("Школа: Безопасный маршрут"); // создаём окно с заголовком
        frame.setSize(520, 260); // ширина высота его
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // закрытие программы
        frame.setLayout(new FlowLayout()); // ставим элементы подряд с переносом строк

        locationLabel.setText("Локация: " + locations[step]); // выводим локацию первого шага
        situationLabel.setText(situations[step]); // выводим описание ситуации первого шага

        btn1.setText(answers[step][0]); // подписываем первую кнопку
        btn2.setText(answers[step][1]); // подписываем вторую кнопку
        btn3.setText(answers[step][2]); // подписываем третью кнопку

        frame.add(locationLabel); // добавляем надпись локации в окно
        frame.add(situationLabel); // добавляем надпись ситуации в окно

        frame.add(btn1); // добавляем первую кнопку
        frame.add(btn2); // добавляем вторую кнопку
        frame.add(btn3); // добавляем третью кнопку

        // действие с кнопками
        btn1.addActionListener(new ActionListener() { // подключаем обработчик к первой кнопке
            public void actionPerformed(ActionEvent e) { // выполняется при клике на btn1
              if (0 == rightAnswer[step]) { // проверяем, верный ли это ответ
                    nextStep(); // переходим к следующему шагу
                } else {
                    errors++; // прибавляем ошибку к счётчику
                    JOptionPane.showMessageDialog(null, explanations[step][0]); // показываем пояснение ошибки
                    btn1.setVisible(false); // прячем неверную кнопку
                }
            }
        });

        btn2.addActionListener(new ActionListener() { // подключаем обработчик ко второй кнопке
            public void actionPerformed(ActionEvent e) { // выполняется при клике на btn2
                if (1 == rightAnswer[step]) { // проверяем, верный ли это ответ
                    nextStep(); // переходим к следующему шагу
                } else {
                    errors++; // прибавляем ошибку к счётчику
                    JOptionPane.showMessageDialog(null, explanations[step][1]); // показываем пояснение ошибки
                    btn2.setVisible(false); // прячем неверную кнопку
                }
            }
        });

        btn3.addActionListener(new ActionListener() { // подключаем обработчик к третьей кнопке
            public void actionPerformed(ActionEvent e) { // выполняется при клике на btn3
                if (2 == rightAnswer[step]) { // проверяем, верный ли это ответ
                    nextStep(); // переходим к следующему шагу
                } else {
                    errors++; // прибавляем ошибку к счётчику
                    JOptionPane.showMessageDialog(null, explanations[step][2]); // показываем пояснение ошибки
                    btn3.setVisible(false); // прячем неверную кнопку
                }
            }
        });

        frame.setVisible(true); // делаем окно видимым
    } 

  //с+метод для переключения на следующий вопрос (или показать итог, когда вопросов нет) 
  //он нужен чтобы не копировать код каждый раз при переходе к следующему вопросу

    static void nextStep() { // переключает сценарий на следующий шаг
        step++; // переходим к следующему номеру шага
        if (step >= locations.length) { // проверяем, не закончились ли шаги
            locationLabel.setText("Готово"); // меняем заголовок на финальный
            situationLabel.setText("Эвакуация завершена. Ошибок: " + errors); // выводим итог и число ошибок
            btn1.setVisible(false); // скрываем первую кнопку
            btn2.setVisible(false); // скрываем вторую кнопку
            btn3.setVisible(false); // скрываем третью кнопку
        } else {
            locationLabel.setText("Локация: " + locations[step]); // обновляем локацию
            situationLabel.setText(situations[step]); // обновляем описание ситуации
            btn1.setText(answers[step][0]); // обновляем текст первой кнопки
            btn2.setText(answers[step][1]); // обновляем текст второй кнопки
            btn3.setText(answers[step][2]); // обновляем текст третьей кнопки
            btn1.setVisible(true); // возвращаем первую кнопку
            btn2.setVisible(true); // возвращаем вторую кнопку
            btn3.setVisible(true); // возвращаем третью кнопку
        }
    }
}
