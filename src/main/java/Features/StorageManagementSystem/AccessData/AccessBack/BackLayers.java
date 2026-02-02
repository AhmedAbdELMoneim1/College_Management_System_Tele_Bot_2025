package Features.StorageManagementSystem.AccessData.AccessBack;

import Features.StorageManagementSystem.SMSUser.SMSUserData;
import TelegramBotAPI.Interfaces.BotInterface;
import TelegramBotAPI.TelegramBotApiFactory;

public interface BackLayers {
    BotInterface Bot = TelegramBotApiFactory.getTelegramBotAPI();
    void accessBack(SMSUserData userData);

}
