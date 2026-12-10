package com.kraemer.arquiteturaspring;

import com.kraemer.arquiteturaspring.todos.MailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoAcessoEmail {

    @Autowired
    private AppProperties properties;

   // @Bean
    public MailSender mailSender(){
        return null;
    }
}
