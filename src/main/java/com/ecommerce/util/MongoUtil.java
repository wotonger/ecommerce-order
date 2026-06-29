package com.ecommerce.util;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 * MongoDB连接工具类
 * 用于管理MongoDB连接（存储未结账订单信息）
 */
public class MongoUtil {
    // MongoDB连接配置 - 请根据实际环境修改
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "ecommerce";
    private static final String COLLECTION_NAME = "unsettled_orders";

    private static MongoClient mongoClient;
    private static MongoDatabase database;
    private static MongoCollection<Document> collection;

    static {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            collection = database.getCollection(COLLECTION_NAME);
        } catch (Exception e) {
            System.err.println("MongoDB连接初始化失败: " + e.getMessage());
        }
    }

    /**
     * 获取未结账订单集合
     */
    public static MongoCollection<Document> getUnsettledOrderCollection() {
        return collection;
    }

    /**
     * 获取MongoDB数据库对象
     */
    public static MongoDatabase getDatabase() {
        return database;
    }

    /**
     * 关闭MongoDB连接
     */
    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}
