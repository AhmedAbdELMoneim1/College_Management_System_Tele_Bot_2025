package TelegramBotAPI;

import TelegramBotAPI.Interfaces.BotInterface;
import Tools.Encoding;

public class Bot implements BotInterface {
    static final StringBuffer REQUEST_BODY = new StringBuffer();

    private static String Bot_Link;
    static int defaultRequestBodyLength;

    static final StringBuffer MESSAGE_ID =  new StringBuffer(12).append("&message_id=");
    static final StringBuffer TEXT =  new StringBuffer(6).append("&text=");

    static final StringBuffer SEND_MESSAGE_PARAMETER = new StringBuffer(20).append("sendMessage?chat_id=");
    static final StringBuffer EDIT_MESSAGE_PARAMETER = new StringBuffer(24).append("editMessageText?chat_id=");
    static final StringBuffer editMessageCaption = new StringBuffer(28).append("editMessageCaption?chat_id=");
    static final StringBuffer REPLY_TO_MESSAGE = new StringBuffer(21).append("&reply_to_message_id=");

    static final InlineKeyboardMarkup INLINE_KEYBOARD_MARKUP_INSTANCE = new InlineKeyboardMarkup();

    public static void setToken(String token, String apiServer, String botName){
        REQUEST_BODY.append(apiServer).append(token).append("/");
        defaultRequestBodyLength = REQUEST_BODY.length();
        Bot_Link = "<a href=\"tg://user?id="+ token.substring(0,10) +"\">"+botName+"</a>";
//        System.out.println("**---> Set Token Into Telegram InterFace Done");
    }

    public static String getBot_Link() {
        return Bot_Link;
    }

    private Bot(){}

    static Bot getINSTANCE(){
        rest();
        return INSTANCE;}

    private static final Bot INSTANCE = new Bot();
    static void rest(){REQUEST_BODY.setLength(defaultRequestBodyLength);}

    @Override
    public MessageMaker sendMessage(String chatId, String text) {
        rest();
        REQUEST_BODY.append(SEND_MESSAGE_PARAMETER).append(chatId).append(TEXT).append(Encoding.get(text));
        return MessageMaker.getINSTANCE();
    }

    @Override
    public MessageMaker editMessage(String chatId, String text, String messageId) {
        rest();
        REQUEST_BODY.append(EDIT_MESSAGE_PARAMETER).append(chatId).append(TEXT).append(Encoding.get(text)).append(MESSAGE_ID).append(messageId);
        return MessageMaker.getINSTANCE();
    }

    private MessageMaker editMessageCaption(String chatId, String text, String messageId) {
        rest();
        REQUEST_BODY.append(editMessageCaption).append(chatId).append(TEXT).append(Encoding.get(text)).append(MESSAGE_ID).append(messageId);
        return MessageMaker.getINSTANCE();
    }

    @Override
    public MessageMaker replyToMessage(String chatId, String text, String messageId) {
        rest();
        REQUEST_BODY.append(SEND_MESSAGE_PARAMETER).append(chatId).append(TEXT).append(Encoding.get(text)).append(REPLY_TO_MESSAGE).append(messageId);
        return MessageMaker.getINSTANCE();
    }

    @Override
    public ChatServices chatService() {
        rest();
        return ChatServices.getINSTANCE();
    }
}
