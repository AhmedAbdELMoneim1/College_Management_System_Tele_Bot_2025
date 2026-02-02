package TelegramBotAPI;

import Tools.Encoding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *   this class to manage commands in menu button of our users
 * <p>
 *   default type mean this command will add to all bot users
 *   if you put command to specific it just will appear in this user type
 * <p>
 *   logic of this class made to make single responsibility when create new features
 * <p>
 *   COMMANDS_SCOPE -> {"userType" : {"command1", "command2"}}
 *   COMMANDS -> {"command name" : StingBuffer of url request body}
 */

public final class MenuButtonCommands {
    static final HashMap<String, List<String>> COMMANDS_SCOPE = new HashMap<>();
    static final HashMap<String, StringBuffer> COMMANDS = new HashMap<>();
    static final HashMap<String, String> DESCRIPTION = new HashMap<>();

    // this part of json format creation
    StringBuffer setCommand = new StringBuffer(22).append("%7B%22command%22%3A%22");  // {"
    StringBuffer setDescription = new StringBuffer(29).append("%22%2C%22description%22%3A%22"); // ","
    StringBuffer setEndHash = new StringBuffer(6).append("%22%7D");    // "}


    static final MenuButtonCommands INSTANCE = new MenuButtonCommands();
    private MenuButtonCommands(){
        COMMANDS_SCOPE.put("default", new ArrayList<>());
        COMMANDS_SCOPE.put("all_commands", new ArrayList<>());
    }

    public static MenuButtonCommands getINSTANCE() {
        return INSTANCE;
    }

    public List<String> getUserCommands(String userType) {
        if (COMMANDS_SCOPE.containsKey(userType)) return COMMANDS_SCOPE.get(userType);
        else return null;
    }

    public static HashMap<String, String> getDESCRIPTION() { return DESCRIPTION; }

    /**
        add Installed Commands To User Type
        -> use this method when you create new type and want to add all commands that this type needed
        !! You must Check if you Installed command first by installNewCommand
        */
    public void addInstalledCommandsToUserType(String userType, String installedCommand, String ...anotherInstalledCommands){
        if (!COMMANDS_SCOPE.containsKey(userType)) COMMANDS_SCOPE.put(userType, new ArrayList<>());
        List<String> commands = COMMANDS_SCOPE.get(userType);
        if (!COMMANDS.containsKey(installedCommand)) throw new NullPointerException("command " + installedCommand + " not found in our bot commands add it first");
        commands.add(installedCommand);
        for (String command: anotherInstalledCommands){
            if (!COMMANDS.containsKey(command))
                throw new NullPointerException("command " + command + " not found in our bot commands add it first");
            commands.add(command);
        }
        COMMANDS_SCOPE.put(userType, commands);
    }

    /**
    install New Command
    -> use this method when you want to add new command to 1 or more users types
     */
    public void installNewCommand(String commandName, String description, String userType , String ...anotherUsersTypes){
        COMMANDS.put(commandName,new StringBuffer(57 + commandName.length() + description.length())
                .append(setCommand).append(commandName).append(setDescription).append(Encoding.get(description)).append(setEndHash)
        );
        DESCRIPTION.put(commandName, description);
        addInstalledCommandsToUserType(userType, commandName);
        addInstalledCommandsToUserType("all_commands", commandName);
        for(String user_type: anotherUsersTypes){
            addInstalledCommandsToUserType("all_commands", commandName);
            addInstalledCommandsToUserType(user_type, commandName);
        }
    }
}
