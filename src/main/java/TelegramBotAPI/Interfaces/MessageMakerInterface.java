package TelegramBotAPI.Interfaces;

import TelegramBotAPI.MessageMaker;

public interface MessageMakerInterface {
    void request();
    MessageMakerInterface setTopicId(String topicIp);
    ReplyMarkupInterface replyMarkup();
    MessageMaker parseMode(String format);
}
