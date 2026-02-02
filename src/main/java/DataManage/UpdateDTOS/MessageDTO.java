package DataManage.UpdateDTOS;

import java.util.HashMap;

public class MessageDTO {

    private HashMap<String, Object> message, from, chat;
    private  String text, userId, chatId, messageId;

    public void updateMessage(HashMap<String, Object> messageData){
        this.message = messageData;
        from = (HashMap<String, Object>) messageData.get("from");
        chat = (HashMap<String, Object>) messageData.get("chat");
        text = (String) messageData.get("text");
        userId = String.valueOf(from.get("id"));
        chatId = String.valueOf(chat.get("id"));
        messageId = String.valueOf(messageData.get("message_id"));
    }

    public HashMap<String, Object> getMessage() {return message;}
    public HashMap<String, Object> getFrom() {return from;}
    public HashMap<String, Object> getChat() {return chat;}
    public String getText() {return text;}
    public String getUserId() {return userId;}
    public String getChatId() {return chatId;}
    public String getMessageId() {return messageId;}
}
