package Features.StorageManagementSystem.AccessData;

import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Interfaces.BotInterface;
import TelegramBotAPI.TelegramBotApiFactory;

public interface AccessLayers {
    BotInterface Bot = TelegramBotApiFactory.getTelegramBotAPI();
    void access(SMSUserData userData, String path);
}
