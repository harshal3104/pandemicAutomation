package com.pandemic.cucumber.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtil {

    private static final ObjectMapper objectMapper=new ObjectMapper();

    
    public static <T> T readJsonFile(String filePath,Class<T> clazz) {
        try {
            return objectMapper.readValue(new File(filePath),clazz);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read JSON file: "+filePath);
        }
    }
}
