package app.dtos;

import app.entities.Topic;

public record TopicDTO (Long id, String topicName){
    public TopicDTO(Topic topic) {
        this(topic.getId(), topic.getTopicName());
    }
}
