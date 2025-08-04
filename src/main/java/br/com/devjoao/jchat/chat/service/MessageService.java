package br.com.devjoao.jchat.chat.service;

import br.com.devjoao.jchat.chat.entity.Message;
import br.com.devjoao.jchat.chat.repository.MessageRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MessageService {

    private MessageRepository repo;

    public List<Message> all() {
        return repo.findAllByOrderByTimestampAsc();
    }

    public void save(Message message) {
        repo.save(message);
    }
}
