package TelegramBotAPI;

import TelegramBotAPI.Interfaces.InlineKeyboardMarkupInterface;
import Tools.Encoding;

public class InlineKeyboardMarkup implements InlineKeyboardMarkupInterface {
    StringBuffer requestBody;

    static final StringBuffer INLINE_KEYBOARD_PARAMETER = new StringBuffer(30).append("%7B%22inline_keyboard%22%3A%5B%5B");
    static final StringBuffer ADD_BUTTON_TEXT = new StringBuffer(22).append("%7B%22text%22%3A%22");
    static final StringBuffer NEXT_RAW = new StringBuffer(9).append("%5D%2C%5B");

    public InlineKeyboardMarkup(){
        requestBody = new StringBuffer();
        requestBody.append(INLINE_KEYBOARD_PARAMETER);
        ButtonActionType.inlineKeyboardMarkup = this; // switch reference of instance -> InlineKeyboardMarkup in ButtonActionType to new Inline instance
    }

    @Override
    public ButtonActionType nextButtonRow(String buttonText) {
        if (requestBody.length() == 33) nextButton(buttonText);
        requestBody.append(NEXT_RAW).append(ADD_BUTTON_TEXT).append(Encoding.get(buttonText));
        //  ],[{"text": "buttonText  -- ", "callback":"[\" \", 5]"}, {........
        return ButtonActionType.getINSTANCE();
    }

    @Override
    public ButtonActionType nextButton(String buttonText) {
        if (requestBody.length() > 33) requestBody.append("%2C");
        requestBody.append(ADD_BUTTON_TEXT).append(Encoding.get(buttonText));
        return ButtonActionType.getINSTANCE();
    }

    @Override
    public void request() {
        if (this != Bot.INLINE_KEYBOARD_MARKUP_INSTANCE) {
//            System.out.println("**---> ERROR Invalid instance.. This Method \"request\" Only With Bot Class in INLINE_BUTTON");
            return;
        }
        Bot.REQUEST_BODY.append(requestBody.append("%5D%5D%7D"));
        MakeRequest.getINSTANCE().request();
    }
}
