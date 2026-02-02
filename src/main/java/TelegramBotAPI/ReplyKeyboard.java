package TelegramBotAPI;

import Tools.Encoding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

public class ReplyKeyboard {
    private ReplyKeyboard(){}
    static final StringBuffer
            BEFORE = new StringBuffer(6).append("%5B%22"),
            AFTER = new StringBuffer(6).append("%22%5D"),
            BACK_BUTTON = new StringBuffer(31).append("%5B%22").append(Encoding.get("\uD83D\uDD19 ")).append("Back%22%5D"),
            REPLY_KEYBOARD_PARAMETER = new StringBuffer(54).append("%7B%22resize_keyboard%22%3Atrue%2C%22keyboard%22%3A%5B");

    static ReplyKeyboard INSTANCE = new ReplyKeyboard();

    static ReplyKeyboard getINSTANCE() {return INSTANCE;}

    public MakeRequest makeButtons(ArrayList<String> buttons){
        return null;
    }

    public MakeRequest makeButtons(LinkedList<String> buttons,
                                   boolean backButton,
                                   HashMap<String,HashMap<String,Object>> userStorage,
                                   ArrayList<String> upperOperations) {
        Bot.REQUEST_BODY.append(REPLY_KEYBOARD_PARAMETER);
        int i = 0;
        if (upperOperations != null) {
            Bot.REQUEST_BODY.append("%5B");
            for (String operation : upperOperations) {
                Bot.REQUEST_BODY.append("%22").append(Encoding.get(operation)).append("%22");
                if (upperOperations.size() > 1 && i < upperOperations.size() - 1) Bot.REQUEST_BODY.append("%2C");
                i++;
            }
        }
        if(i != 0) Bot.REQUEST_BODY.append("%5D%2C"); //],[
        i = 0;
        for (String path: buttons) {
            Bot.REQUEST_BODY.append(BEFORE).append(Encoding.get(String.valueOf(userStorage.get(path).get("name")))).append(AFTER);
            if (buttons.size()>1 && i<buttons.size()-1) Bot.REQUEST_BODY.append("%2C");
            i++;
        }
        if (backButton){
            if (!buttons.isEmpty()) Bot.REQUEST_BODY.append("%2C");
            Bot.REQUEST_BODY.append(BACK_BUTTON);
        }
        Bot.REQUEST_BODY.append("%5D%7D");
        return MakeRequest.getINSTANCE();
    }

    public MakeRequest makeButtons(LinkedList<String> buttons,
                                   boolean backButton,
                                   ArrayList<String> upperOperations) {
        Bot.REQUEST_BODY.append(REPLY_KEYBOARD_PARAMETER);
        int i = 0;
        if (upperOperations != null) {
            Bot.REQUEST_BODY.append("%5B");
            for (String operation: upperOperations) {
                Bot.REQUEST_BODY.append("%22").append(Encoding.get(operation)).append("%22");
                if (upperOperations.size()>1 && i<upperOperations.size()-1) Bot.REQUEST_BODY.append("%2C");
                i++;
            }
        }
        if(i != 0) Bot.REQUEST_BODY.append("%5D%2C");

        i = 0;
        for (String path: buttons) {
            Bot.REQUEST_BODY.append(BEFORE).append(Encoding.get(path)).append(AFTER);
            if (buttons.size()>1 && i<buttons.size()-1) Bot.REQUEST_BODY.append("%2C");
            i++;
        }
        if (backButton){
            if (!buttons.isEmpty()) Bot.REQUEST_BODY.append("%2C");
            Bot.REQUEST_BODY.append(BACK_BUTTON);
        }
        Bot.REQUEST_BODY.append("%5D%7D");
        return MakeRequest.getINSTANCE();
    }
}
