package com.king.kafka;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

public class ProductSerializer implements Serializer<Object> {

    private final JsonMapper objectMapper = new JsonMapper();

    @Override
    public byte[] serialize(String topic, Object data) {
        if (data == null) {
            return null;
        }

        try {
            return objectMapper.writeValueAsBytes(data);
        } catch (JacksonException exception) {
            throw new SerializationException("Failed to serialize Product for topic " + topic, exception);
        }
    }
}
