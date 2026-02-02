package Features.Commands.DefaultCommands;

import DataManage.User.USER;
import Features.Actions;

public class Info implements Actions {
    static Info INSTANCE = new Info();
    public static Info getINSTANCE() {return INSTANCE;}

    private Info(){
        menuButtons.installNewCommand("info", "get bot info","default");
    }

    private static final String INFO_MSG = """
            📚 Welcome, Professors and Students to EDULinkBot,
            this bot is made to help both of you in his roles.
            
            ❇️ Bot Features:
            
                📝 Send/submit assignments with set deadlines.
                📂 Share files seamlessly.
            
            🌟 What's New?
            
            We've been working hard to make the bot even better for you! Here are the latest updates:
            
                Assignment Deadlines: ⏳
                Add deadlines to assignments, and students will receive reminders automatically before the due date.
            
                File Sharing: 📁
                Send multiple files to your students in one go, saving you time and effort.
            
            💫 Who are we?
            you can know if you write /about_us .
            
            """;

    @Override
    public void run(USER user) {
        bot.sendMessage(user.getUserId(),INFO_MSG).request();
    }
}
