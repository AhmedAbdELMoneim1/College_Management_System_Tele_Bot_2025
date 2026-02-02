package Main;
import TelegramBotAPI.Bot;
import Tools.Request;
import DataManage.SystemData;

public class Setup {
    private static final String OUR_URL = SystemData.dotenv.get("OUR_URL");
    private static final String TELEGRAM_API_SERVER = SystemData.dotenv.get("TELEGRAM_API_SERVER");
    private static final String BOT_TOKEN = SystemData.dotenv.get("BOT_TOKEN");

    public static void get() {
        Bot.setToken(BOT_TOKEN, TELEGRAM_API_SERVER, "EduBot");
        Request.request(TELEGRAM_API_SERVER + BOT_TOKEN + "/setWebhook?url=" + OUR_URL + "webhook");
    }
}



