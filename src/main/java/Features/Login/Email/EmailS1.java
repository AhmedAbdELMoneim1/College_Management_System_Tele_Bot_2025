package Features.Login.Email;

import DataManage.JsonManage.DataOperations;
import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;

public class EmailS1 implements Actions {
    private static final String askForEmail = "ممكن الايميل الجامعي الخاص بحضرتك ";
    @Override
    public void run(USER user) {
        CallbackDTO callback = user.getLastCallbackData();
        bot.editMessage(user.getUserId(), askForEmail, callback.getMessageId()).request();
        user.getSNI().put("currentFunc", "EmailS2");
        DataOperations.getInstance().saveGuestData(user.getUserId(), user.getSNI());
    }
}
