package com.lhy.okhttp.domain.response;// ProxyResponse.java
import com.lhy.okhttp.domain.entity.ProxyInfo;

import java.util.List;

public class ProxyResponse {
    private String code;
    private List<ProxyInfo> data;
    private String requestId;

    // getter and setter
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public List<ProxyInfo> getData() { return data; }
    public void setData(List<ProxyInfo> data) { this.data = data; }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
}