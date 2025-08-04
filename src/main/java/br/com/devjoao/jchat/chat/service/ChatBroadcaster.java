package br.com.devjoao.jchat.chat.service;

import br.com.devjoao.jchat.chat.entity.Message;
import org.springframework.stereotype.Component;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

@Component
public class ChatBroadcaster {

    private final CopyOnWriteArrayList<Consumer<Message>> listeners = new CopyOnWriteArrayList<>();
    
    public void register(Consumer<Message> listener) {
        listeners.add(listener);
    }

    public void unregister(Consumer<Message> listener) {
        listeners.remove(listener);
    }

    public void broadcast(Message message) {
        listeners.forEach(listener -> listener.accept(message));
    }
}
