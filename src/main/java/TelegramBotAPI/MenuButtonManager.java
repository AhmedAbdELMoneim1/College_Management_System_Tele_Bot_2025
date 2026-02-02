package TelegramBotAPI;

import java.util.HashMap;
import java.util.List;

public class MenuButtonManager {
    private MenuButtonManager(){}

    private static final MenuButtonManager INSTANCE = new MenuButtonManager();

    private static final StringBuffer setCommands = new StringBuffer(28).append("setMyCommands?commands=%5B");
    private static final StringBuffer setDefault = new StringBuffer(52).append("%5D&scope=%7B%22type%22%3A%22all_private_chats%22%7D");
    private static final StringBuffer TURN_ON_MENU_BUTTON = new StringBuffer(77).append("setChatMenuButton?%7D%22menu_button%22%3A%7D%22type%22%3A%22commands%22%7D%7D");

    public static MenuButtonManager getINSTANCE() {
        return INSTANCE;
    }

    public MakeRequest turnOnMenuButton(){
        Bot.REQUEST_BODY.append(TURN_ON_MENU_BUTTON);
        return MakeRequest.getINSTANCE();
    }

    public MakeRequest resetMenuButtons(){
        Bot.REQUEST_BODY.append(setCommands).append(setDefault);
        return MakeRequest.getINSTANCE();
    }

    public MakeRequest setDefaultMenuButtons(){
        HashMap<String, List<String>> scope = MenuButtonCommands.COMMANDS_SCOPE;
        HashMap<String, StringBuffer> commands = MenuButtonCommands.COMMANDS;
        List<String> commandsScope = scope.get("all_commands");
        Bot.rest();
        Bot.REQUEST_BODY.append(setCommands);
        for (int i = 0; i<commandsScope.size(); i++){
            if (i > 0) Bot.REQUEST_BODY.append("%2C");
            Bot.REQUEST_BODY.append(commands.get(commandsScope.get(i)));
        }
        Bot.REQUEST_BODY.append(setDefault);
        return MakeRequest.getINSTANCE();
    }
}
