package com.lhy.okhttp.utils;

import com.google.gson.Gson;
import com.lhy.okhttp.domain.entity.ProxyInfo;
import com.lhy.okhttp.domain.response.ProxyResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProxyParser {
    public static List<ProxyInfo> parseProxies(String json) {
        Gson gson = new Gson();
        ProxyResponse response = gson.fromJson(json, ProxyResponse.class);
        if ("SUCCESS".equals(response.getCode())) {
            return response.getData();
        } else {
            throw new RuntimeException("获取代理失败: " + response.getCode());
        }
    }
}