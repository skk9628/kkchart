package com.skk.common;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author zhongzb
 * @date 2021/05/27
 */
@SpringBootApplication(scanBasePackages = {"com.skk.common"})
@MapperScan({"com.skk.common.**.mapper"})
public class KkchatCustomApplication {
    public static void main(String[] args) {
        SpringApplication.run(KkchatCustomApplication.class,args);
    }

}