package TelegramBotAPI;

import TelegramBotAPI.Interfaces.ButtonActionTypeInterface;
import Tools.Encoding;

public class ButtonActionType implements ButtonActionTypeInterface {
    static final ButtonActionType INSTANCE = new ButtonActionType();
    static InlineKeyboardMarkup inlineKeyboardMarkup;

    static final StringBuffer
            CALLBACK_PARAMETER = new StringBuffer(34).append("%22%2C%22callback_data%22%3A%22%5B%5C%22") // ","callback_data":"[/"
            , COPY_PARAMETER_START = new StringBuffer(43).append("%22%2C%22copy_text%22%3A%7B%22text%22%3A%22") // ","copy_text":{"text":"
            , SWITCH_INLINE_QUERY_CURRENT_CHAT = new StringBuffer(50).append("%22%2C%22switch_inline_query_current_chat%22%3A%22")
            , COPY_PARAMETER_END = new StringBuffer(9).append("%22%7D%7D")// "}}]]}
            , URL_PARAMETER = new StringBuffer(21).append("%22%2C%22url%22%3A%22") // ","url":";
            , SWITCH_CHAT_PARAMETER = new StringBuffer(66).append("%22%2C%22switch_inline_query_chosen_chat%22%3A%7B%22query%22%3A%22") //  ","switch_inline_query_chosen_chat":{"query":"
            , ALLOW_USER_CHATS = new StringBuffer(28).append("%2C%22allow_user_chats%22%3A")// ,"allow_user_chats":
            , ALLOW_GROUP_CHATS = new StringBuffer(29).append("%2C%22allow_group_chats%22%3A");  // ,"allow_group_chats":

    private ButtonActionType(){}

    static ButtonActionType getINSTANCE() {return INSTANCE;}

    @Override
    public InlineKeyboardMarkup callback(String callbackListE0, Object... callbackList) {
        inlineKeyboardMarkup.requestBody.append(CALLBACK_PARAMETER).append(callbackListE0).append("%5C%22");
        for (Object element : callbackList) {
            if (element instanceof Integer) inlineKeyboardMarkup.requestBody.append("%2C").append(element);
            else if (element instanceof String)
                inlineKeyboardMarkup.requestBody.append("%2C%5C%22").append(element).append("%5C%22");
            else {
//                System.out.println("**---> ERROR Only String and Integer are allowed. In Create CallBack");
                return null;}
        }
        inlineKeyboardMarkup.requestBody.append("%5D%22%7D");
        return inlineKeyboardMarkup;
    }

    @Override
    public InlineKeyboardMarkup copyMessage(String textCopy) {
        inlineKeyboardMarkup.requestBody.append(COPY_PARAMETER_START).append(Encoding.get(textCopy)).append(COPY_PARAMETER_END);
        return inlineKeyboardMarkup;
    }

    @Override
    public InlineKeyboardMarkup urlButton(String url) {
        inlineKeyboardMarkup.requestBody.append(URL_PARAMETER).append(Encoding.get(url)).append("%22%7D");
        return inlineKeyboardMarkup;
    }

    @Override
    public InlineKeyboardMarkup chooseAnotherChat(String textWillSend, Boolean allowUserChats, Boolean allowGroupChats) {
        inlineKeyboardMarkup.requestBody.append(SWITCH_CHAT_PARAMETER).append(Encoding.get(textWillSend)).append("%22");
        if(allowUserChats) inlineKeyboardMarkup.requestBody.append(ALLOW_USER_CHATS).append("true");
        if(allowGroupChats) inlineKeyboardMarkup.requestBody.append(ALLOW_GROUP_CHATS).append("true");
        inlineKeyboardMarkup.requestBody.append("%7D%7D");
        return inlineKeyboardMarkup;
    }

    public InlineKeyboardMarkup switch_inline_query_current_chat(String query) {
        inlineKeyboardMarkup.requestBody.append(SWITCH_INLINE_QUERY_CURRENT_CHAT).append(Encoding.get(query)).append("%22%7D");
        return inlineKeyboardMarkup;
    }
}