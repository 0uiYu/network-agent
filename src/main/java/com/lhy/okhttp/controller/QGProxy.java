package com.lhy.okhttp.controller;
import okhttp3.*;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
public class QGProxy {
    final static String proxyIp = "您的代理IP";
    final static Integer proxyPort = 0;
    final static String authKey = "请改成您的Key";
    final static String password = "请改成您的AuthPwd";
    public Response request() throws IOException {
        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyIp, proxyPort));
        OkHttpClient client = new OkHttpClient.Builder()
        .proxy(proxy)
        .proxyAuthenticator((route, response) -> {
            String credential = Credentials.basic(authKey, password);
            return response.request().newBuilder().header("Proxy-Authorization", credential).build();
        }).
        build();
        Request request = new Request.Builder().url("https://share.proxy.qg.net/get?key=O17D9PGZ&num=100").get().build();
        return client.newCall(request).execute();
    }
    public static void main(String[] args) {
        QGProxy qgProxy = new QGProxy();
        try {
            Response resp = qgProxy.request();
            System.out.println(resp.body().string());
        } catch (Exception e) {
            System.out.printf("failed to proxy: %s\n", e.getMessage());
        }
    }
}