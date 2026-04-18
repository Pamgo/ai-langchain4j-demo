package com.byterun.ailangchain4jdemo.part2.product;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component("productTools")
public class ProductTools {

    private static final Map<String, ProductInfo> PRODUCT_MAP = Map.of(
            "华为笔记本", new ProductInfo("华为笔记本", "5星好评", 10000, true, "3天"),
            "苹果笔记本", new ProductInfo("苹果笔记本", "5星好评", 20000, true,  "5天"),
            "小米笔记本", new ProductInfo("小米笔记本", "一般", 30000, false,  "5天")
    );

    @Tool(name = "检查商品库存")
    public String checkStock(String productName) {
        ProductInfo productInfo = PRODUCT_MAP.get(productName);
        if (productInfo == null) {
            return "抱歉，没有这个『"+productName+"』商品";
        }
        return productInfo.isStock() ? productName +",有货" : productName + ",无货";
    }

    @Tool(name = "查询商品价格")
    public String queryPrice(String productName) {
        ProductInfo productInfo = PRODUCT_MAP.get(productName);
        if (productInfo == null) {
            return "抱歉，没有这个『"+productName+"』商品";
        }
        return "商品" + productName + "价格是：" + productInfo.getPrice();
    }

    @Tool(name = "查询商品评价")
    public String queryComment(String productName) {
        ProductInfo productInfo = PRODUCT_MAP.get(productName);
        if (productInfo == null) {
            return "抱歉，没有这个『"+productName+"』商品";
        }
        return "商品" + productName + "评价是：" + productInfo.getEvaluation();
    }
    @Tool(name = "查询配送时间")
    public String queryDeliveryTime(String productName) {
        ProductInfo productInfo = PRODUCT_MAP.get(productName);
        if (productInfo == null) {
            return "抱歉，没有这个『"+productName+"』商品";
        }
        return "商品" + productName + "配送时间是：" + productInfo.getDeliveryTime();
    }
}
