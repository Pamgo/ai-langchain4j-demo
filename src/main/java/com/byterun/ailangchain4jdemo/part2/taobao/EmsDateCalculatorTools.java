package com.byterun.ailangchain4jdemo.part2.taobao;

import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

@Slf4j
@Component("emsDateCalculatorTools")
public class EmsDateCalculatorTools {

    @Tool(value = "计算指定天数后的具体日期", name = "emsDateCalculatorTools-date")
    String date(Integer days) {
        System.out.println("计算指定天数后的具体");
        LocalDateTime current = LocalDateTime.now();
        int remainingDays = days;

        while (remainingDays > 0) {
            current = current.plusDays(1);
            DayOfWeek dayOfWeek = current.getDayOfWeek();
            if (dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
                remainingDays--;
            }
        }
        return current.toString();
    }
}
