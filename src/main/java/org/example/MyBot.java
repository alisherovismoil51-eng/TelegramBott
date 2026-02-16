package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    Database database= new Database();


    @Override
    public void onUpdateReceived(Update update) {
        if(update.hasMessage() && update.getMessage().hasText()){

                Long chatid = update.getMessage().getChatId();
                String text = update.getMessage().getText();

                String firstname = update.getMessage().getChat().getFirstName();
                String lastname = update.getMessage().getChat().getLastName();
                String userName = update.getMessage().getChat().getUserName();

                if (text.equals("/start")){
                    Users users = new Users(chatid , firstname , lastname , userName);
                    database.create(users);
                    SendMessage sendMessage = new SendMessage();
                    sendMessage.setChatId(chatid);
                    sendMessage.setText("Hello" + "\nfirstname:" + firstname);

                    try {
                        execute(sendMessage);
                    } catch (TelegramApiException e) {
                        throw new RuntimeException(e);
                    }

                }
        }
    }

    @Override
    public String getBotUsername() {
        return "@sdgagfa_bot";
    }

    @Override
    public String getBotToken() {
        return "8261393471:AAFUy85WCyml1US0P1n5ounnZ5YehoYrOK8";
    }
}
