package com.kirkis1.model;

public class ConsoleNotifier implements Notifier {

    @Override
    public void send(String text){
        System.out.println(text);
    }
}
