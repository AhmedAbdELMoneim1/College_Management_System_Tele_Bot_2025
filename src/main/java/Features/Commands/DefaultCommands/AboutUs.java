package Features.Commands.DefaultCommands;

import DataManage.User.USER;
import Features.Actions;

public class AboutUs implements Actions {
    static AboutUs INSTANCE = new AboutUs();
    public static AboutUs getINSTANCE() {return INSTANCE;}

    private static final String CONTENTS_MSG = """
        🤖 **Bot Creators** \s
        
        👨‍💻 **Ahmed AbdELMoneim** \s
        👨‍💻 **Ahmed Hassan** \s
        👨‍💻 **AbdELTawab Sayed** \s
        
        📚 **Subject:** Computer Science Project \s
        👨‍🏫 **Professor:** Dr. Sayed Taha \s
        
        🎓 **2nd Year (2022-2027)** \s
        🏫 **Faculty of Engineering, Fayoum University** \s
        
        📧 **Contact Emails:** \s
        - 📩 ahmedmonem154@gmail.com \s
        - 📩 ah2880@fayoum.edu.eg \s
        - 📩 abdaltwabsayed89@gmail.com \s
        """;

    public static String getContentsMsg() {
        return CONTENTS_MSG;
    }

    public AboutUs(){
        menuButtons.installNewCommand("about_us", "Bot Creatures Info", "default");;
    }

    @Override
    public void run(USER user) {
        bot.sendMessage(user.getUserId(), CONTENTS_MSG).parseMode("Markdown").request();
    }
}
