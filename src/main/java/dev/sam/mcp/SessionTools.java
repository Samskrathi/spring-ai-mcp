package dev.sam.mcp;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class SessionTools {

    private static final Logger logger = LoggerFactory.getLogger(SessionTools.class);
    private List<Session> sessions =  new ArrayList<>();

    private final ObjectMapper objectMapper;
    public SessionTools(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Tool(name="spring-io-sessions", description = "Load sessions from Spring I/O 2025")
    public List<Session> findAllSessions() {
        return sessions;
    }

    @PostConstruct
    public void init() {
        logger.info("Loading Sessions from JSON file 'sessions.json'");
        try(InputStream inputStream = SessionTools.class.getResourceAsStream("/sessions.json")) {
            var data = objectMapper.readValue(inputStream, ConferenceData.class);
            this.sessions = data.sessions();

        } catch (IOException e) {
            logger.error(e.getMessage());
            throw new RuntimeException("Failed to read session from sessions.json");
        }

    }




}
