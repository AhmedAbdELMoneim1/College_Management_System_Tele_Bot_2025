package TelegramBotAPI.Interfaces;

public interface ButtonActionTypeInterface {
    InlineKeyboardMarkupInterface callback(String callbackListE0,Object ...callbackList);
    InlineKeyboardMarkupInterface copyMessage(String textCopy);
    InlineKeyboardMarkupInterface urlButton(String url);
    InlineKeyboardMarkupInterface chooseAnotherChat(String textWillSend, Boolean allowUserChats, Boolean allowGroupChats);
    InlineKeyboardMarkupInterface switch_inline_query_current_chat(String query);
}
