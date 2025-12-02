package br.com.produtor.configuracao;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class KafkaConfig {
    @Bean
    public NewTopic criarTopico(
            @Value("${spring.kafka.topico.produtor-kafka}") String nome,
            @Value("${spring.kafka.particoes}") int numParticao, @Value("${spring.kafka.replicas}") short replicas
    ) {
        return new NewTopic(nome, numParticao, replicas);
    }
}