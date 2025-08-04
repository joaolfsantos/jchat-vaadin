package br.com.devjoao.jchat.chat.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Message {

    @Id
    @GeneratedValue
    private Long id;

    private String sender;
    private String text;
    private Instant timestamp;
    private boolean fromBot;

    public Message(String sender, String text, boolean fromBot) {
        this.sender = sender;
        this.text = text;
        this.timestamp = Instant.now();
        this.fromBot = fromBot;
    }
}
