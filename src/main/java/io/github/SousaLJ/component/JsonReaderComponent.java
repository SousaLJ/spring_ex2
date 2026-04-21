package io.github.SousaLJ.component;

import io.github.SousaLJ.annotation.Loga;
import io.github.SousaLJ.model.Pessoa;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
public class JsonReaderComponent {

    @Loga
    public List<Pessoa> lerJson()
            throws Exception {

        ObjectMapper mapper =
                new ObjectMapper();

        try(InputStream is =
                    getClass()
                            .getClassLoader()
                            .getResourceAsStream(
                                    "pessoas.json"
                            )) {

            if(is == null){
                throw new RuntimeException(
                        "Arquivo não encontrado"
                );
            }

            return Arrays.asList(
                    mapper.readValue(
                            is,
                            Pessoa[].class
                    )
            );
        }
    }
}