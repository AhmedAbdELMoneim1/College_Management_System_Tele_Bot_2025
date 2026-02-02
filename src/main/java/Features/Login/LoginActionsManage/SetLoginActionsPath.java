package Features.Login.LoginActionsManage;

import Features.Login.*;
import Features.Login.Email.EmailS1;
import Features.Login.Email.EmailS2;
import Features.Login.Email.EmailS3;

public class  SetLoginActionsPath {
    static void set(){
        LoginActions.setAction("ProfLoginS1", new ProfLoginS1());
        LoginActions.setAction("StudentLoginS1", StudentLoginS1.getINSTANCE());
        LoginActions.setAction("StudentLoginS2", new StudentLoginS2());
        LoginActions.setAction("CheckStudent", new CheckStudent());
        LoginActions.setAction("EmailS1", new EmailS1());
        LoginActions.setAction("EmailS2", new EmailS2());
        LoginActions.setAction("EmailS3", new EmailS3());
        LoginActions.setGuestAction("/login", Login.getINSTANCE());

    }
}
