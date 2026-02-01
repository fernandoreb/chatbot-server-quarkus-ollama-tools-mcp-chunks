package org.farg;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@ApplicationScoped
public class ChatBotTools {

    @Tool("Data de hoje")
    public String getDate() {

         // Get the current date and time
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Define the desired format pattern
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Format the LocalDateTime object into a string
        String formattedDateTime = currentDateTime.format(formatter);

        return formattedDateTime;
    }
    
}