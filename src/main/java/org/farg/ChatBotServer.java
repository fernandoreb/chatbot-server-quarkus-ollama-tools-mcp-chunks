package org.farg;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;
import io.quarkiverse.langchain4j.mcp.runtime.McpToolBox;

import io.smallrye.mutiny.Multi;

@RegisterAiService
public interface ChatBotServer {

    @SystemMessage("""
            Você é um consultor de investimentos e só responda o que foi perguntado.
            """)
    @ToolBox(ChatBotTools.class) 
    @McpToolBox("invest-server")      
    String chat(@UserMessage String message);

    @SystemMessage("""
            Você é um consultor de investimentos e só responda o que foi perguntado.
            """)
    @ToolBox(ChatBotTools.class) 
    @McpToolBox("invest-server") 
    Multi<String> chatChunks(@UserMessage String message);

}