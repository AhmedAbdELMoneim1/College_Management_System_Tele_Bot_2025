package Features;

import DataManage.SystemData;
import TelegramBotAPI.Interfaces.BotInterface;
import TelegramBotAPI.MenuButtonCommands;
import TelegramBotAPI.TelegramBotApiFactory;



public interface ActionsData {
    SystemData data = SystemData.getInstance();
    BotInterface bot = TelegramBotApiFactory.getTelegramBotAPI();
    MenuButtonCommands menuButtons = MenuButtonCommands.getINSTANCE();

    String SMSGroupChatId =  SystemData.dotenv.get("SMSGroupChatId");
    String ADMINS_GROUP_ID =  SystemData.dotenv.get("ADMINS_GROUP_ID");
}
