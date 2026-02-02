package TelegramBotAPI;

import Tools.Request;

import java.util.ArrayList;
import java.util.HashMap;

public class Forward {
    final StringBuffer REQUEST_BODY = new StringBuffer().append(Bot.REQUEST_BODY.substring(0,Bot.defaultRequestBodyLength));
    final static StringBuffer FORWARD_MESSAGES_PARAMETER = new StringBuffer(24).append("forwardMessages?chat_id=");
    final static StringBuffer FORWARD_MESSAGE_PARAMETER = new StringBuffer(23).append("forwardMessage?chat_id=");
    final static StringBuffer FROM_CHAT_ID  = new StringBuffer(14).append("&from_chat_id=");
    final static StringBuffer MESSAGE_IDS =  new StringBuffer(16).append("&message_ids=%5B");

    final static Forward INSTANCE = new Forward();
    private Forward(){}
    public static Forward getINSTANCE() {return INSTANCE;}

    public String messageId(String toChatId, String fromChatId, String messageId){
        REQUEST_BODY.setLength(Bot.defaultRequestBodyLength);
        REQUEST_BODY.append(FORWARD_MESSAGE_PARAMETER).append(toChatId).append(FROM_CHAT_ID).append(fromChatId)
                .append(Bot.MESSAGE_ID).append(messageId);
        HashMap<String,Object> responseBody =  Request.requestGetResponseHashMap(REQUEST_BODY.toString());
        if (responseBody != null)
            if (responseBody.containsKey("result")) {
                HashMap<String, Object> result = ((HashMap<String, Object>) responseBody.get("result"));
                if (result.get("message_id") != null)
                    return String.valueOf(result.get("message_id"));
            }
        return null;
    }

    public void messagesIds(String toChatId, String fromChatId, ArrayList<String> messagesIds){
        REQUEST_BODY.setLength(Bot.defaultRequestBodyLength);
        REQUEST_BODY.append(FORWARD_MESSAGES_PARAMETER).append(toChatId).append(FROM_CHAT_ID).append(fromChatId).append(MESSAGE_IDS);
        int i = 0;
        for (String messageId: messagesIds) {
            REQUEST_BODY.append("%22").append(messageId).append("%22");
            if (messagesIds.size()>1 && i<messagesIds.size()-1) REQUEST_BODY.append("%2C");
            i++;
        }
        REQUEST_BODY.append("%5D");
        Request.request(REQUEST_BODY.toString());
    }
}
