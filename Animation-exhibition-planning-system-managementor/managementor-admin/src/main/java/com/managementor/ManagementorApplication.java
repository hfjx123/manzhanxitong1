package com.managementor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 启动程序
 *
 * @author managementor
 */
@EnableAsync
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class ManagementorApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(ManagementorApplication.class, args);
        System.out.println("🌱(◕‿◕)  Spring启动成功   ヽ(´▽`)ノ  \n" +
                "   .~.      .~.     \n" +
                "  .'-leaf-.'        \n" +
                " :  Spring :       \n" +
                "  `._     _.'      \n" +
                "     `~`~`         ");
    }
}
