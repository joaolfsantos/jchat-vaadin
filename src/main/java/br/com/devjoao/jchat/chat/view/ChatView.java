package br.com.devjoao.jchat.chat.view;

import br.com.devjoao.jchat.chat.entity.Message;
import br.com.devjoao.jchat.chat.service.ChatBroadcaster;
import br.com.devjoao.jchat.chat.service.MessageService;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.List;

@Route("/")
public class ChatView extends VerticalLayout {

    private String username;
    private final MessageList chat = new MessageList();
    private final List<MessageListItem> messages = new ArrayList<>();
    private final MessageService chatService;
    private final ChatBroadcaster broadcaster;

    public ChatView(MessageService chatService, ChatBroadcaster broadcaster) {
        this.chatService = chatService;
        this.broadcaster = broadcaster;

        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        askUsername();
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        broadcaster.register(this::receiveBroadcast);
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        broadcaster.unregister(this::receiveBroadcast);
    }

    private void startChat() {
        setJustifyContentMode(JustifyContentMode.START);
        MessageInput input = new MessageInput(this::onMessage);

        add(chat, input);
        setSizeFull();
        expand(chat);
        input.setWidth("100%");

        loadChatHistory();
    }

    private void onMessage(MessageInput.SubmitEvent submitEvent) {
        String text = submitEvent.getValue();
        if (text == null || text.trim().isEmpty()) {
            return;
        }

        Message newMessage = new Message(username, text, false);
        chatService.save(newMessage);

        broadcaster.broadcast(newMessage);
    }

    private void receiveBroadcast(Message message) {
        getUI().ifPresent(ui -> ui.access(() -> addMessageToList(message)));
    }

    private void loadChatHistory() {
        messages.clear();
        List<Message> history = chatService.all();
        messages.addAll(history.stream()
                .map(this::convertToMessageListItem)
                .toList());
        chat.setItems(messages);
    }

    private void addMessageToList(Message message) {
        MessageListItem item = convertToMessageListItem(message);
        messages.add(item);
        chat.setItems(new ArrayList<>(messages));
    }

    private MessageListItem convertToMessageListItem(Message message) {
        int colorIndex = message.getSender().equals(this.username) ? 1 : 2;

        MessageListItem item = new MessageListItem(
                message.getText(),
                message.getTimestamp(),
                message.getSender());
        item.setUserColorIndex(colorIndex);
        return item;
    }

    private void askUsername() {
        VerticalLayout usernameLayout = new VerticalLayout();
        usernameLayout.setAlignItems(Alignment.CENTER);
        TextField usernameField = new TextField("Digite seu nome para entrar no chat");
        Button startButton = new Button("Entrar");
        usernameLayout.add(new H1("Chat em Tempo Real"), usernameField, startButton);

        startButton.addClickListener(click -> {
            username = usernameField.getValue();
            if (username != null && !username.trim().isEmpty()) {
                remove(usernameLayout);
                startChat();
            }
        });
        usernameField.addKeyPressListener(Key.ENTER, event -> startButton.click());
        add(usernameLayout);
    }
}
