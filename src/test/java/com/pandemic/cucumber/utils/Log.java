package com.pandemic.cucumber.utils;

import org.apache.log4j.Logger;

public class Log {
    public static Logger getLogger(Class<?> clazz) {
        return Logger.getLogger(clazz);
    }
}
