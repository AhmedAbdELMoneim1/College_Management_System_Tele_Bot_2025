package Features.Commands.DefaultCommands;

import DataManage.User.USER;
import Features.Actions;

public class Start implements Actions {
    static Start INSTANCE = new Start();

    public static Start getINSTANCE() {return INSTANCE; }

    private static final String START_MSG =
            """
            Hi there! 👋🏼
            Welcome to our bot! 🤖

            We’ve designed this bot to enhance the learning experience in group settings—connecting lecturers and students seamlessly. 🎓✨

            📝 Note: This bot is specifically created to manage and support our college lecturers and students effectively.

            🔑 Not logged in yet?
            Use /login to get started!

            ℹ️ Want to know more?
            Type /info for additional details.

            ❓ Need help?
            Access assistance with /help.

            📜 About Us:
            Type /about_us to learn about the Bot creators.
            """;

    public static String getStartMsg() {
        return START_MSG;
    }

    private Start(){
        menuButtons.installNewCommand("start", "start message", "default");;
    }

    @Override
    public void run(USER user) {
      bot.sendMessage(user.getUserId(), START_MSG).request();
    }
}
