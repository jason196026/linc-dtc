package com.linc.dtc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

/**
 * 启动程序
 *
 * @author ruoyi
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class LincDtcApplication {
    public static void main(String[] args) {
        SpringApplication.run(LincDtcApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  灵犀终端连接器启动成功   ლ(´ڡ`ლ)ﾞ  \n");
    }
}
