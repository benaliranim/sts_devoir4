package com.ranim.meubles;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import com.ranim.meubles.entities.Meuble;

@SpringBootApplication
public class MeublesApplication implements CommandLineRunner {

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(MeublesApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        repositoryRestConfiguration.exposeIdsFor(Meuble.class);
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    // @PostConstruct
    // void init_users() {
    //     userService.addRole(new Role(null, "ADMIN"));
    //     userService.addRole(new Role(null, "AGENT"));
    //     userService.addRole(new Role(null, "USER"));
    //     userService.saveUser(new User(null, "admin", "123", true, null));
    //     userService.saveUser(new User(null, "ranim", "123", true, null));
    //     userService.saveUser(new User(null, "user1", "123", true, null));
    //     userService.addRoleToUser("admin", "ADMIN");
    //     userService.addRoleToUser("ranim", "AGENT");
    //     userService.addRoleToUser("ranim", "USER");
    //     userService.addRoleToUser("user1", "USER");
    // }
}