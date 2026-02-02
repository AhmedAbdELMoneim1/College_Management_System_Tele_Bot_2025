package TelegramBotAPI;

import TelegramBotAPI.Interfaces.ReplyMarkupInterface;

public class ReplyMarkup implements ReplyMarkupInterface {
    static final ReplyMarkup INSTANCE = new ReplyMarkup();

    static final StringBuffer REMOVE_REPLY_KEYBOARD_PARAMETER = new StringBuffer(34).append("%7B%22remove_keyboard%22%3Atrue%7D");

    private ReplyMarkup(){}

    static ReplyMarkup getINSTANCE(){return INSTANCE;}

    @Override
    public ButtonActionType inlineKeyboard(String FirstButton) {
        Bot.INLINE_KEYBOARD_MARKUP_INSTANCE.requestBody.setLength(33);
        ButtonActionType.inlineKeyboardMarkup = Bot.INLINE_KEYBOARD_MARKUP_INSTANCE; // switch instance in ButtonActionType to be default instance of InlineKeyboardMarkup
        return Bot.INLINE_KEYBOARD_MARKUP_INSTANCE.nextButton(FirstButton);
    }

    @Override
    public MakeRequest inlineKeyboard(InlineKeyboardMarkup inlineKeyboardButtons) {
        Bot.REQUEST_BODY.append(inlineKeyboardButtons.requestBody).append("%5D%5D%7D");
        return MakeRequest.getINSTANCE();
    }

    public ReplyKeyboard replyKeyboard(){
        return ReplyKeyboard.getINSTANCE();
    }

    @Override
    public MakeRequest stopReplyKeyboardButton() {
        Bot.REQUEST_BODY.append(REMOVE_REPLY_KEYBOARD_PARAMETER);
        return MakeRequest.getINSTANCE();
    }
}
