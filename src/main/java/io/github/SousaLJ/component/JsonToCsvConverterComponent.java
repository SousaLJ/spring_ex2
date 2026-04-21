package io.github.SousaLJ.component;

import io.github.SousaLJ.annotation.Loga;
import io.github.SousaLJ.model.Pessoa;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JsonToCsvConverterComponent {

    @Loga
    public String converter(
            List<Pessoa> pessoas) {

        StringBuilder csv =
                new StringBuilder();

        csv.append(
                "nome,idade,cpf,curso\n");

        for(Pessoa p : pessoas){

            csv.append(
                            p.getNome())
                    .append(",")

                    .append(
                            p.getIdade())
                    .append(",")

                    .append(
                            p.getCpf())
                    .append(",")

                    .append(
                            p.getCurso())
                    .append("\n");
        }

        return csv.toString();
    }
}