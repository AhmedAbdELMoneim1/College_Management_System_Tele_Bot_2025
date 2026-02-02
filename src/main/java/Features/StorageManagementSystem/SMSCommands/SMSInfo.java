package Features.StorageManagementSystem.SMSCommands;

import DataManage.User.USER;
import Features.Actions;
import TelegramBotAPI.MenuButtonCommands;

public class SMSInfo implements Actions {
    static String smsInfo =
            """
            ✨ Welcome to the Storage Management System!
            
            📂 This feature is designed to help you save your files in folder-like structures and share them effortlessly with anyone using the bot.
            
            🔹 Organize your data like a pro.
            🔹 Leverage unlimited cloud storage via Telegram seamlessly.
            
            👨‍🏫 Specially for Professors:
            You can share files or folders directly with your students or groups, making collaboration more efficient! 🎓📚
            """;

    private SMSInfo(){}

    static {
        MenuButtonCommands.getINSTANCE().installNewCommand("sms_info","info about sms feature",
                "default");
    }

    static SMSInfo INSTANCE = new SMSInfo();
    public static SMSInfo getINSTANCE() {return INSTANCE;}

    @Override
    public void run(USER user) {
        bot.sendMessage(user.getUserId(), smsInfo).request();
    }
}
