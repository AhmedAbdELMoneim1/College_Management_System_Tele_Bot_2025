package TelegramBotAPI.Interfaces;

import TelegramBotAPI.InlineKeyboardMarkup;
import TelegramBotAPI.MakeRequest;
import TelegramBotAPI.ReplyKeyboard;

public interface ReplyMarkupInterface{
    MakeRequest inlineKeyboard(InlineKeyboardMarkup inlineKeyboardButtons);
    ButtonActionTypeInterface inlineKeyboard(String FirstButton);
    ReplyKeyboard replyKeyboard();
    MakeRequest stopReplyKeyboardButton();
}
