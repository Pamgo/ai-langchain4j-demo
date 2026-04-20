package com.byterun.ailangchain4jdemo.part1.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.segment.TextSegment;

import java.util.ArrayList;
import java.util.List;

public class MyAnswerSplit implements DocumentSplitter {
    public static final String SPLIT_EXP = "答案：";
    @Override
    public List<TextSegment> split(Document document) {
        // 根据答案进行分割
        List<TextSegment> textSegments = new ArrayList<>();
        String text = document.text();
        String[] split = text.split(SPLIT_EXP);
        for (String s : split) {
            TextSegment textSegment = TextSegment.from(s);
            textSegments.add(textSegment);
        }
        return textSegments;
    }
}
