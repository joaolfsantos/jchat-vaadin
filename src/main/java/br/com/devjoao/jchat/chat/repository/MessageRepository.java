package br.com.devjoao.jchat.chat.repository;


import br.com.devjoao.jchat.chat.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findAllByOrderByTimestampAsc();
}