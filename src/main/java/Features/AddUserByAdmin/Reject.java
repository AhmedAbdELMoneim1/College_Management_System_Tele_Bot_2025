package Features.AddUserByAdmin;

import DataManage.UpdateDTOS.CallbackDTO;
import DataManage.User.USER;
import Features.Actions;

public class Reject implements Actions {
    @Override
    public void run(USER user) {
        CallbackDTO callback = user.getLastCallbackData();

        bot.editMessage(callback.getChatId(), callback.getMessageText() + "\nRejected", callback.getMessageId()).setTopicId("2").request();
        bot.sendMessage(String.valueOf(callback.getCallBackData().get(1)), "⚠\uFE0F Sry Your Promotion Request Was Rejected").request();
    }
}
