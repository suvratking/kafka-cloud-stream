package com.king.kafka;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.lang.reflect.InvocationTargetException;

public class ProductDeserializer implements Deserializer<Object> {

    private static final String PRODUCT_CLASS_NAME = "com.king.dto.Product";

    private final JsonMapper objectMapper = new JsonMapper();

    @Override
    public Object deserialize(String topic, byte[] data) {
        if (data == null || data.length == 0) {
            return null;
        }

        try {
            JsonNode node = objectMapper.readTree(data);
            Class<?> productClass = Class.forName(PRODUCT_CLASS_NAME, true, Thread.currentThread().getContextClassLoader());
            return productClass.getDeclaredConstructor(Long.class, String.class)
                    .newInstance(node.path("id").isNull() ? null : node.path("id").asLong(), node.path("name").asString(null));
        } catch (JacksonException | ClassNotFoundException | NoSuchMethodException | InstantiationException |
                 IllegalAccessException | InvocationTargetException exception) {
            throw new SerializationException("Failed to deserialize Product from topic " + topic, exception);
        }
    }
}
