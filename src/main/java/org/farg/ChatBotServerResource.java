package org.farg;

import org.jboss.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/chat")
public class ChatBotServerResource {

    private static final Logger LOG = Logger.getLogger(ChatBotServerResource.class);

    @Inject
    ChatBotServer chatBotServer;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public ChatResponse getChat(ChatPrompt prompt){

        LOG.info("Pergunta recebida:"+prompt.getMsg());

        String resp = chatBotServer.chat(prompt.getMsg());
        
        ChatResponse chatResponse = new ChatResponse("Data received successfully!", resp);

        LOG.info("Resposta:"+resp);

        return chatResponse;
    }

}
