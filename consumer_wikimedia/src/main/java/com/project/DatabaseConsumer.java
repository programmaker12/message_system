package com.project;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class DatabaseConsumer {

private EventEntityRepository eventEntityRepository;

    public DatabaseConsumer(EventEntityRepository eventEntityRepository) {
        this.eventEntityRepository = eventEntityRepository;
    }

    @KafkaListener(topics = "wikimedia_change", groupId = "myGroup")
 public void consume (String eventMessage) {
     log.info(String.format("Message recieved -> %s", eventMessage));
     EventEntity eventEntity = new EventEntity();
     eventEntity.setEventData(eventMessage);
     eventEntityRepository.save(eventEntity);

 }
}
