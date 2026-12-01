package app.controllers;

import app.daos.TopicDAO;
import app.dtos.TopicDTO;
import app.entities.Topic;
import io.javalin.http.Context;

import java.util.List;

public class TopicsController {
    TopicDAO topicDAO;

    public TopicsController(TopicDAO topicDAO) {
        this.topicDAO = topicDAO;
    }

    public void getTopics(Context ctx){
        List<Topic> topics = topicDAO.getAll();
        List<TopicDTO> dto = topics.stream()
                        .map(TopicDTO::new)
                        .toList();
        ctx.json(dto);
    }
}
