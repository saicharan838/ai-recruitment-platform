package com.saicharan.ai_recruitment_platform.config;


import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;


@Configuration
public class PgVectorConfig {


    public DataSource pgVectorDataSource() {

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();


        dataSource.setDriverClassName(
                "org.postgresql.Driver"
        );


        dataSource.setUrl(
                "jdbc:postgresql://localhost:5432/ai_recruitment_rag"
        );


        dataSource.setUsername("postgres");

        dataSource.setPassword("");


        return dataSource;
    }



    @Bean
    public VectorStore vectorStore(
            EmbeddingModel embeddingModel
    ) {


        JdbcTemplate jdbcTemplate =
                new JdbcTemplate(
                        pgVectorDataSource()
                );


        return PgVectorStore.builder(
                        jdbcTemplate,
                        embeddingModel
                )
                .dimensions(768)
                .build();

    }

}