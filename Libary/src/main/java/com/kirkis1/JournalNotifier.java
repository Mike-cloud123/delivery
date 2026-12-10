package com.kirkis1;

import com.kirkis1.model.Notifier;

import java.util.ArrayList;
import java.util.List;

public class JournalNotifier implements Notifier {

    private final List<String> messages = new ArrayList<>();

    @Override
    public void send(String text) {
        messages.add(text);
    }

    public List<String> getMessages() {
        return new ArrayList<>(messages);
    }
}
