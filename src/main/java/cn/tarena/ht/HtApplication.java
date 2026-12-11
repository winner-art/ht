package cn.tarena.ht;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
@MapperScan("cn.tarena.ht.mapper")
public class HtApplication {

    public static void main(String[] args) {
        SpringApplication.run(HtApplication.class, args);
    }
}
