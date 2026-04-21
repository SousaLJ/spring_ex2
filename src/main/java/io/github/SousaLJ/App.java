package io.github.SousaLJ;

import io.github.SousaLJ.component.CsvWriterComponent;
import io.github.SousaLJ.component.JsonReaderComponent;
import io.github.SousaLJ.component.JsonToCsvConverterComponent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Hello world!
 */
@SpringBootApplication
public class App implements CommandLineRunner {
    @Autowired
    private JsonReaderComponent reader;

    @Autowired
    private JsonToCsvConverterComponent converter;

    @Autowired
    private CsvWriterComponent writer;

    public static void main(String[] args) {

        SpringApplication.run(
                App.class,
                args
        );
    }

    @Override
    public void run(String... args)
            throws Exception {

        var pessoas =
                reader.lerJson();

        String csv =
                converter.converter(
                        pessoas
                );

        writer.escrever(csv);
    }
}
