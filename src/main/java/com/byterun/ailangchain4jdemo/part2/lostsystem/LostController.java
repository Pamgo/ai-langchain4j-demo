package com.byterun.ailangchain4jdemo.part2.lostsystem;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.byterun.ailangchain4jdemo.common.PageParam;
import com.byterun.ailangchain4jdemo.common.R;
import com.byterun.ailangchain4jdemo.part2.lostsystem.assistant.LostIntentionAiAssistant;
import com.byterun.ailangchain4jdemo.part2.lostsystem.bean.ChatHistory;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostProperty;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostRegChatHistory;
import com.byterun.ailangchain4jdemo.part2.lostsystem.service.AiChatService;
import com.byterun.ailangchain4jdemo.part2.lostsystem.service.LostChatMemoryService;
import com.byterun.ailangchain4jdemo.part2.lostsystem.service.LostChatPropertyService;
import jakarta.servlet.http.PushBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/lost")
@RestController
public class LostController {
    private final LostIntentionAiAssistant lostIntentionAiAssistant;
    private final AiChatService aiChatService;
    private final LostChatMemoryService lostChatMemoryService;
    private final LostChatPropertyService lostChatPropertyService;

    @GetMapping("/chat")
    public String chat(@RequestParam("userId") String userId,
                       @RequestParam("message") String message) {
        return lostIntentionAiAssistant.chat(userId, message);
    }

    @GetMapping(value = "/chatStream", produces = "text/event-stream;charset=utf-8")
    public Flux<String> chatStream(@RequestParam("userId") String userId,
                                   @RequestParam("message") String message) {
        return lostIntentionAiAssistant.chatStream(userId, message);
    }

    /**
     *  测试例子：
     *  我是张三，我丢失了一个黑色的三角形的钱包，里面有400块钱和三张中国银行卡，属于一个海外代购的LV牌子，如果有人拾取到请联系我15655524410
     */
    @GetMapping(value = "/chatStream2", produces = MediaType.TEXT_EVENT_STREAM_VALUE + ";charset=utf-8")
    public Flux<String> chatStream2(@RequestParam("userId") String userId,
                                   @RequestParam("message") String message) {
        return Flux.just(aiChatService.chatSse(userId, message));
    }

    /**
     * 获取会话历史记录
     * @param sessionId
     * @param pageParam
     * @return
     */
    @GetMapping("/getChatHistory")
    public R<IPage<LostRegChatHistory>> getChatHistoryPagelist(@RequestParam("sessionId") String sessionId,
                                                               PageParam pageParam) {
        return R.success(lostChatMemoryService.getChatHistoryPagelist(sessionId, pageParam));
    }

    @DeleteMapping("/clearChatHistory")
    public void clearChatHistory(@RequestParam("sessionId") String sessionId,
                                 @RequestParam(value = "historyId", required = false) String historyId) {
        lostChatMemoryService.clearChatHistory(sessionId,historyId);
    }

    @GetMapping("/getLostPropertyPagelist")
    public R<IPage<LostProperty>> getLostPropertyPagelist(@RequestParam("sessionId") String sessionId,
                                                          PageParam pageParam) {
        return R.success(lostChatPropertyService.getLostPropertyPagelist(sessionId, pageParam));
    }

    @GetMapping("/embeddingIndex")
    public String embeddingIndex() {
        return aiChatService.embeddingIndex();
    }

    @GetMapping("/embeddingQuery")
    public List<String> embeddingQuery(@RequestParam("message") String message) {
        return aiChatService.embeddingQuery(message);
    }
}
