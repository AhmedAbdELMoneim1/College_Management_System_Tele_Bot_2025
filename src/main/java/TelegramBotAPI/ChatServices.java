package TelegramBotAPI;

import TelegramBotAPI.Interfaces.ChatServicesInterface;

import java.util.HashMap;
import java.util.HashSet;

public class ChatServices implements ChatServicesInterface {
    static final ChatServices INSTANCE = new ChatServices();
    static final StringBuffer PIN_MSG = new StringBuffer(23).append("pinChatMessage?chat_id=");
    static final StringBuffer IS_CHAT_MEMBER = new StringBuffer(22).append("getChatMember?chat_id=");
    static final StringBuffer USER_ID = new StringBuffer(9).append("&user_id=");
    static final StringBuffer GET_CHAT_MEMBER_COUNT = new StringBuffer(27).append("getChatMemberCount?chat_id=");
    HashSet<String> usersNotInGroup =new HashSet<>(); //Creator, Administrator, Member, Restricted, Left, Kicked, Banned

    private ChatServices(){
        usersNotInGroup.add("left");
        usersNotInGroup.add("kicked");
        usersNotInGroup.add("banned");
    }

    static ChatServices getINSTANCE() {
        return INSTANCE;
    }

    @Override
    public HashMap<String, Object> getChatAdministrators() {
        return null;
    }

    @Override
    public Integer getChatMemberCount(String chat_id){
        Bot.REQUEST_BODY.append(GET_CHAT_MEMBER_COUNT).append(chat_id);
        HashMap<String, Object> responseBody = MakeRequest.getINSTANCE().requestGetResponse();
        if (responseBody != null)
            if (responseBody.containsKey("result"))
                return (Integer) responseBody.get("result");
        return null;
    }
    @Override
    public void pinMessage(String chat_id, String message_id){
        Bot.REQUEST_BODY.append(PIN_MSG).append(chat_id).append(Bot.MESSAGE_ID).append(message_id);
        MakeRequest.getINSTANCE().request();
    }

    @Override
    public Boolean isChatMember(String userId, String chatId) {
        Bot.REQUEST_BODY.append(IS_CHAT_MEMBER).append(chatId).append(USER_ID).append(userId);
        HashMap<String, Object> responseBody = MakeRequest.getINSTANCE().requestGetResponse();
        if (responseBody != null)
            if (responseBody.containsKey("result"))
                return !usersNotInGroup.contains(
                        String.valueOf(((HashMap<String, Object>) responseBody.get("result")).get("status")));
        return false;
    }
}
