package com.demo.ajf.aichat.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;



import dev.langchain4j.service.UserMessage;
import reactor.core.publisher.Flux;

public interface AiCoderHelperService {

    @SystemMessage("你是ajf")
    String chat(@MemoryId int memoryId, @UserMessage String message);

    // 流式对话
    @SystemMessage(fromResource = "system-prompt.txt")
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String userMessage);
}
