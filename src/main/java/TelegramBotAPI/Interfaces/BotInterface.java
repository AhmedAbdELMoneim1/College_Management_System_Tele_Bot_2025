package TelegramBotAPI.Interfaces;

public interface BotInterface {
    MessageMakerInterface sendMessage(String chatId, String text);
    MessageMakerInterface editMessage(String chatId, String text, String messageId);
    MessageMakerInterface replyToMessage(String chatId, String text, String messageId);
    ChatServicesInterface chatService();
}
