package com.demo.ajf.aichat.ai.tools;


import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;

import java.sql.Time;
import java.time.LocalDateTime;

@Slf4j
public class TimeTool {

    @Tool(name = "toolToGetCurrentTime",value = """
            If the user ask current time , then use this tool to give the answer,
            the response is a time string.
            """)
    public LocalDateTime searchTime() {
        LocalDateTime now = LocalDateTime.now();
        return now;
    }
}
