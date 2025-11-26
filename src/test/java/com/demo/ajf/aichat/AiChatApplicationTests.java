package com.demo.ajf.aichat;

import com.demo.ajf.aichat.ai.AiCoderHelperService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest

class AiChatApplicationTests {

    @Resource
    private AiCoderHelperService aiCoderHelperService;


    @Test
    void chatByAiService() {
        String chat = aiCoderHelperService.chat(0,"苏州，上海，北京，天气如何？");
        String chat2 = aiCoderHelperService.chat(0,"现在几点了？");
        log.info(chat);
        log.info(chat2);
    }
}
