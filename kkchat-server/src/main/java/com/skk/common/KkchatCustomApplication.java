package com.skk.common;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/**
 * @author zhongzb
 * @date 2021/05/27
 */
@SpringBootApplication(scanBasePackages = {"com.skk.common"})
@MapperScan({"com.skk.common.**.mapper"})
@ServletComponentScan
public class KkchatCustomApplication {
    public static void main(String[] args) {
        SpringApplication.run(KkchatCustomApplication.class,args);
    }

}