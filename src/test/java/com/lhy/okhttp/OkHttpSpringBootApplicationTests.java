package com.lhy.okhttp;

import com.lhy.okhttp.domain.entity.ProxyInfo;
import com.lhy.okhttp.utils.ProxyParser;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @since 2025/10/28 15:41
 */

@SpringBootTest
public class OkHttpSpringBootApplicationTests {

    @Autowired
    private ProxyParser proxyParser;

    @Test
    void test(){
        System.out.println("测试方法一：加了注解");
    }

    void test1(){
        System.out.println("测试方法二：没加注解");
    }

    public static void main(String[] args) {
        System.out.println("测试方法三：这是一个main方法");
    }

    @Test
    void test2() throws IOException {
        // 定义你要使用的代理服务器地址和端口
        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("60.188.79.113", 20055));

        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(10,TimeUnit.SECONDS)
                .readTimeout(10,TimeUnit.SECONDS)
                .build();

        Request request = new Request.Builder()
                .url("https://share.proxy.qg.net/get?key=O17D9PGZ&num=100")
                .build();
        Response response = client.newCall(request).execute();
        String string = response.body().string();
        System.out.println(string);

        List<ProxyInfo> proxyInfos = proxyParser.parseProxies(string);
        proxyInfos.stream().forEach(proxyinfo -> {
            String server = proxyinfo.getServer();
            String[] parts = server.split(":");
            String host = parts[0];
            int port = Integer.parseInt(parts[1]);
            System.out.println("Host: " + host + ", Port: " + port);
        });

    }



}
