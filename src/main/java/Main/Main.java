package Main;
import DataManage.SetFeaturesActionsPath;
import Main.CheckLayers.CheckLayer1.CheckUpdateType;
import TelegramBotAPI.MenuButtonManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class Main {

    public static void main(String[] args) {
        Setup.get();
        SetFeaturesActionsPath.set();
//        MenuButtonManager.getINSTANCE().resetMenuButtons().request();
        MenuButtonManager.getINSTANCE().setDefaultMenuButtons().request();
        SpringApplication.run(Main.class, args);
    }

    @PostMapping("/webhook")
    public ResponseEntity<?> handleWebhook(@RequestBody HashMap<String, Object> update) {
        // here we receive all request come to our bot in /webhook uri ... data come into json and run handleUpdate to handle it
        try {
//            System.out.println(update);
            CheckUpdateType.check(update);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            return ResponseEntity.status(HttpStatus.OK).body(Map.of("status", "ok"));
        }
    }
}
