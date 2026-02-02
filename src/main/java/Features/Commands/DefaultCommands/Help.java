package Features.Commands.DefaultCommands;

import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.MenuButtonCommands;

import java.util.List;

public class Help implements Actions {
    StringBuilder messageText = new StringBuilder(64).append("Your commands :");

    static Help INSTANCE = new Help();
    public static Help getINSTANCE() {return INSTANCE;}
    private Help(){
        menuButtons.installNewCommand("help", "You need some help?", "default");
    }

    @Override
    public void run(USER user) {
        String userId = user.getUserId();
        messageText.setLength(15);

        List<String> default_commands = menuButtons.getUserCommands("default");
        if(default_commands != null) for (String command: default_commands) messageText.append("\n/").append(command)
                .append(" ").append(MenuButtonCommands.getDESCRIPTION().get(command));

        if (!user.isNewerUser()){
            List<String> commands = menuButtons.getUserCommands(user.getSNI().get("type"));
            if(commands != null) for (String command: commands)
                messageText.append("\n/").append(command).append(" ").append(MenuButtonCommands.getDESCRIPTION().get(command));
        }

        bot.sendMessage(userId,messageText.toString()).request();
    }
}
