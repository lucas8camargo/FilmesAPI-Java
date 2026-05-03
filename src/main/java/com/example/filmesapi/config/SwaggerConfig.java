package com.example.filmesapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do Swagger / OpenAPI 3.
 * Equivalente ao builder.Services.AddSwaggerGen() do ASP.NET Core.
 * Acesse: http://localhost:8080/swagger-ui.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Cadastro de Filmes")
                        .version("1.0")
                        .description("""
                                API REST para gerenciamento de um catálogo de filmes.
                                
                                **Formato das datas:**
                                - `anoLancamento` → `dd/MM/yyyy` (ex: `24/03/1972`)
                                - `dataCriacao` → preenchido automaticamente no formato `dd/MM/yyyy HH:mm`
                                
                                **Observação:** Esta API não utiliza DTOs. Os dados são manipulados diretamente nos modelos.
                                """)
                        .contact(new Contact()
                                .name("Projeto de Estudo")
                                .email("estudo@example.com")));
    }
}
