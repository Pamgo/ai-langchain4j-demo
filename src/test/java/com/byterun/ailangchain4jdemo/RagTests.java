package com.byterun.ailangchain4jdemo;

import com.byterun.ailangchain4jdemo.part1.rag.MyAnswerSplit;
import com.byterun.ailangchain4jdemo.part2.taobao.TaobaoAssistant;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentParser;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.ClassPathDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentByLineSplitter;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.*;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class RagTests {
    @Autowired
    private EmbeddingModel embeddingModel;
    @Autowired
    private EmbeddingStore<TextSegment> embeddingStore; // 使用自定义的pinecone向量数据库
    @Test
    void contextLoads() {
    }

    @Test
    void testRag() {
        Document document = ClassPathDocumentLoader.loadDocument("rag-chinese-answer.md");
        InMemoryEmbeddingStore<TextSegment> memoryEmbeddingStore = new InMemoryEmbeddingStore<>();
        /**
         * EmbeddingStoreIngestor.ingest
         *  方法内部做以下几个动作：
         *  1、分割文档
         *  2、文本向量化
         *  3、原始分割文档和文本向量化数据进行存储
         */
        EmbeddingStoreIngestor.ingest(document, memoryEmbeddingStore);
        System.out.println(memoryEmbeddingStore);
    }

    @Test
    void testRagSplit() {
        Document document = ClassPathDocumentLoader.loadDocument("rag-chinese-answer.md");
        InMemoryEmbeddingStore<TextSegment> memoryEmbeddingStore = new InMemoryEmbeddingStore<>();

        // 文档切割：将每个文档按每段进行分割，最大 300 字符，每次重叠最多 30 个字符
        DocumentByParagraphSplitter documentByParagraphSplitter =
                new DocumentByParagraphSplitter(50, 30);
        // 按行分割
       /* DocumentByLineSplitter documentByLineSplitter =
                new DocumentByLineSplitter(50, 30);*/
        /**
         * EmbeddingStoreIngestor.ingest
         *  方法内部做以下几个动作：
         *  1、分割文档
         *  2、文本向量化
         *  3、原始分割文档和文本向量化数据进行存储
         */
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(documentByParagraphSplitter)
                .embeddingStore(memoryEmbeddingStore)
                .build();
        ingestor.ingest(document);
        System.out.println(memoryEmbeddingStore);
    }

    @Test
    void testRagEmbeddingModel() {
        Response<Embedding> embed = embeddingModel.embed("你好，我是向量模型");
        System.out.println("向量维度：" + embed.content().vector().length);
        System.out.println("向量输出: " + embed.toString());
    }

    @Test
    void testEmbeddingStore() {
        TextSegment textSegment = TextSegment.from("我喜欢语文");
        Response<Embedding> embedding = embeddingModel.embed(textSegment);
        // 存入向量数据库
        embeddingStore.add(embedding.content(), textSegment);
    }

    @Test
    void testEmbeddingStoreSearch() {
        // 提问问题
        TextSegment textSegment = TextSegment.from("我最喜欢的科目是什么");
        Response<Embedding> embedding = embeddingModel.embed(textSegment);
        // 构造搜索的请求对象
        EmbeddingSearchRequest searchRequest = EmbeddingSearchRequest.builder()
                .queryEmbedding(embedding.content())
                .maxResults(1).build();
        // 请求相似度检索
        EmbeddingSearchResult<TextSegment> searchResult = embeddingStore.search(searchRequest);
        EmbeddingMatch<TextSegment> match = searchResult.matches().get(0);
        // 打印相似度得分
        System.out.println(match.score());
        // 打印文本
        System.out.println(match.embedded().text());
    }

    @Test
    void testStoreTaobaoRag() {
        // 创建文档解析器
        DocumentParser documentParser = new TextDocumentParser();
        // 加载并解析文档
        Document document = ClassPathDocumentLoader.loadDocument("rag-taobao.md", documentParser);
        // 创建文档分割器
        //DocumentSplitter documentSplitter = new MyAnswerSplit();
        DocumentByParagraphSplitter documentSplitter = new DocumentByParagraphSplitter(50, 30);
        // 分割文档
        List<TextSegment> textSegments = documentSplitter.split(document);
        // 将分割的文档进行向量转化
        Response<List<Embedding>> listResponse = embeddingModel.embedAll(textSegments);
        // 将向量对应的文档和向量数据存入到向量数据库中
        embeddingStore.addAll(listResponse.content(), textSegments);

    }

    @Test
    void embeddingStoreSearchTaobao() {
        Response<Embedding> embed = embeddingModel.embed("多久可以发货");
        EmbeddingSearchRequest searchRequest = EmbeddingSearchRequest.builder()
                .queryEmbedding(embed.content())
                .minScore(0.5)
                .maxResults(1).build();
        EmbeddingSearchResult<TextSegment> searchResult = embeddingStore.search(searchRequest);
        EmbeddingMatch<TextSegment> match = searchResult.matches().get(0);
        System.out.println(match.score());
        System.out.println(match.embedded().text());
    }

    @Autowired
    private TaobaoAssistant taobaoAssistant;
    @Test
    void embeddingStoreSearchTaobaoAiService() {
        String result = taobaoAssistant.search("1", "我现在下单的话，多久发货，具体是什么日期");
        System.out.println(result);
    }
}
