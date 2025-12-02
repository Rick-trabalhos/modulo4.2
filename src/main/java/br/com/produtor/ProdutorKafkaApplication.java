package br.com.produtor;

import br.com.produtor.evento.PublicadorEventos;
import br.com.produtor.entidade.Mensagem;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class ProdutorKafkaApplication implements CommandLineRunner {
    private final PublicadorEventos producer;

    public ProdutorKafkaApplication(PublicadorEventos producer) {
        this.producer = producer;
    }

    public static void main(String[] args) {
        SpringApplication.run(ProdutorKafkaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        producer.enviarMensagem(new Mensagem("Mensagem Kafka"));
    }
}
