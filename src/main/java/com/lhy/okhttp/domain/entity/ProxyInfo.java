package com.lhy.okhttp.domain.entity;

// ProxyInfo.java
public class ProxyInfo {
    private String proxy_ip;       // 实际出口 IP
    private String server;        // 代理服务器地址:端口（用于连接）
    private String area;          // 地区
    private String isp;           // 运营商
    private String deadline;      // 过期时间

    // 注意：JSON 中是 proxy_ip，要加注解或用 setter 匹配
    public void setProxy_ip(String proxyIp) {
        this.proxy_ip = proxyIp;
    }

    // getter 方法
    public String getProxyIp() { return proxy_ip; }
    public String getServer() { return server; }
    public String getArea() { return area; }
    public String getIsp() { return isp; }
    public String getDeadline() { return deadline; }

    @Override
    public String toString() {
        return "ProxyInfo{" +
                "proxyIp='" + proxy_ip + '\'' +
                ", server='" + server + '\'' +
                ", area='" + area + '\'' +
                ", isp='" + isp + '\'' +
                '}';
    }
}