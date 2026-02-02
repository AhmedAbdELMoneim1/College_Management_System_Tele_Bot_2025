package TelegramBotAPI.Interfaces;

public interface InlineKeyboardMarkupInterface extends RequestInterface{
    ButtonActionTypeInterface nextButtonRow(String buttonText);
    ButtonActionTypeInterface nextButton(String buttonText);
}
