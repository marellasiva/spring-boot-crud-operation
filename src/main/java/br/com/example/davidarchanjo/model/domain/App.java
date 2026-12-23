package br.com.example.davidarchanjo.model.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "applications")
public class App {

    @Id
    @GeneratedValue
    private Long id;

    private String author;

    private String name;

    private String version;

    public App() {}

    // All-args constructor
    public App(Long id, String author, String name, String version) {
        this.id = id;
        this.author = author;
        this.name = name;
        this.version = version;
    }

    // Explicit getter
    public Long getId() {
        return id;
    }

    // Explicit builder pattern implementation
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String author;
        private String name;
        private String version;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder author(String author) {
            this.author = author;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public App build() {
            return new App(id, author, name, version);
        }
    }
}
