package TelegramBotAPI.Interfaces;

import java.util.HashMap;

public interface ChatServicesInterface {
    HashMap<String, Object> getChatAdministrators();
    Integer getChatMemberCount(String chatId);
    void pinMessage(String chat_id, String message_id);
    Boolean isChatMember(String userId, String chatId);
}
