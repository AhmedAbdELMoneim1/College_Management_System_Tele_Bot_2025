package TelegramBotAPI;

import TelegramBotAPI.Interfaces.BotInterface;

public class TelegramBotApiFactory {
    public static BotInterface getTelegramBotAPI(){
        return  Bot.getINSTANCE();
    }
    public static InlineKeyboardMarkup getInlineKeyboard(){
        return new InlineKeyboardMarkup();
    }
}
