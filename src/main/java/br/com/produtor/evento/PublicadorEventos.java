package br.com.produtor.evento;

import br.com.produtor.entidade.Mensagem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.kafka.core.KafkaTemplate;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Component
public class PublicadorEventos {
    private final KafkaTemplate<String, Mensagem> kafkaTemplate;
    private final String nomeDoTopico;

    public PublicadorEventos(
            KafkaTemplate<String, Mensagem> kafkaTemplate,
            @Value("${spring.kafka.topico.produtor-kafka}") String nomeDoTopico
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.nomeDoTopico = nomeDoTopico;
    }

    public void enviarMensagem(Mensagem mensagem)
            throws ExecutionException, InterruptedException, TimeoutException {

        kafkaTemplate
                .send(nomeDoTopico, UUID.randomUUID().toString(), mensagem)
                .get(5000, TimeUnit.MILLISECONDS);
    }
}
