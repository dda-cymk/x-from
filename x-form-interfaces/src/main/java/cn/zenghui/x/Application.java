package cn.zenghui.x;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * 应用启动入口
 */
@SpringBootApplication
@ComponentScan("cn.zenghui.x")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
