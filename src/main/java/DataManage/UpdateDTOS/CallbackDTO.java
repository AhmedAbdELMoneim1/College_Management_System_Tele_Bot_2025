package DataManage.UpdateDTOS;

import Tools.JsonReader;

import java.util.HashMap;
import java.util.List;

public class CallbackDTO {
    private HashMap<String, Object> callBackQuery, message, from, chat;
    private String userId, chatId, messageId, messageText;
    private List<Object> callBackData;

    public void updateCallBack(HashMap<String, Object> callBackQuery){
        this.callBackQuery = callBackQuery;
        message = (HashMap<String, Object>) callBackQuery.get("message");
        from = (HashMap<String, Object>) callBackQuery.get("from");
        callBackData = JsonReader.list(String.valueOf(callBackQuery.get("data")));
        chat = (HashMap<String, Object>) message.get("chat");
        userId = String.valueOf(from.get("id"));
        chatId = String.valueOf(chat.get("id"));
        messageId = String.valueOf(message.get("message_id"));
        messageText = String.valueOf(message.get("text"));;
    }

    public HashMap<String, Object> getCallBackQuery() {return callBackQuery;}
    public HashMap<String, Object> getMessage() {return message;}
    public HashMap<String, Object> getFrom() {return from;}
    public HashMap<String, Object> getChat() {return chat;}
    public String getUserId() {return userId;}
    public String getChatId() {return chatId;}
    public String getMessageText() {if (messageText != null) return messageText; else return "";}
    public String getMessageId() {return messageId;}
    public List<Object> getCallBackData() {return callBackData;}
}
