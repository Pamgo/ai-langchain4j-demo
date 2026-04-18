package com.byterun.ailangchain4jdemo.part2.lostsystem.aop;

import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostRegChatHistoryMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostRegChatHistory;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class ChatFlowAop {
    @Autowired
    private LostRegChatHistoryMapper lostRegChatHistoryMapper;

    private final String userRole = "0"; // 用户消息
    private final String aiRole = "1"; // Ai消息

    @Pointcut("@annotation(com.byterun.ailangchain4jdemo.part2.lostsystem.aop.ChatFlow)")
    public void pointcut() {
    }

    @Around("pointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String sessionId = (String) args[0];
        String message = (String) args[1];
        log.info("sessionId:{},message:{}", sessionId, message);
        this.saveChatMemory(sessionId, message, userRole);
        Object result = joinPoint.proceed();
        this.saveChatMemory(sessionId, (String) result, aiRole);
        return result;
    }

    private void saveChatMemory(String sessionId, String message, String userRole) {
        LostRegChatHistory history = new LostRegChatHistory();
        history.setSessionId(sessionId);
        history.setRole(userRole);
        history.setContent(message);
        lostRegChatHistoryMapper.insert(history);
    }
}
