package TelegramBotAPI;

import TelegramBotAPI.Interfaces.MessageMakerInterface;
import Tools.Request;

public class MessageMaker implements MessageMakerInterface {
    final static StringBuffer TOPIC_MESSAGE = new StringBuffer(19).append("&message_thread_id=");
    final static StringBuffer REPLY_MARKUP_PARAMETER = new StringBuffer(14).append("&reply_markup=");
    final static StringBuffer PARSE_MODE = new StringBuffer(12).append("&parse_mode=");
    final static MessageMaker INSTANCE = new MessageMaker();
    private MessageMaker(){}

    public static MessageMaker getINSTANCE() {return INSTANCE;}


    @Override
    public void request() {
        Request.request(Bot.REQUEST_BODY.toString());
    }

    @Override
    public MessageMaker setTopicId(String topicId) {
        Bot.REQUEST_BODY.append(TOPIC_MESSAGE).append(topicId);
        return INSTANCE;
    }

    /**
     * You can use markdown-style or HTML-style
     * <a href="https://core.telegram.org/bots/api#formatting-options">...</a>
     */
    @Override
    public MessageMaker parseMode(String format){
        Bot.REQUEST_BODY.append(PARSE_MODE).append(format);
        return INSTANCE;
    }

    @Override
    public ReplyMarkup replyMarkup() {
        Bot.REQUEST_BODY.append(REPLY_MARKUP_PARAMETER);
        return ReplyMarkup.getINSTANCE();
    }
}
