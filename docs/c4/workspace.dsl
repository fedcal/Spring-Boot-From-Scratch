workspace "Spring Boot From Scratch" "Percorso didattico Spring Boot 3" {

    model {
        student = person "Studente" "Sviluppatore junior-mid che impara Spring Boot"
        contributor = person "Contributor" "Sviluppatore che apre PR sul progetto"

        sbfs = softwareSystem "Spring Boot From Scratch" "Applicazione di esempio + percorso didattico" {
            api = container "REST API" "Spring Boot 3 / Java 21" "Esegue la logica di business e serve gli endpoint REST"
            db = container "PostgreSQL" "RDBMS" "Persiste task, utenti e refresh token" "Database"
        }

        github = softwareSystem "GitHub" "Hosting repo + Actions + Pages" "External"
        maven = softwareSystem "Maven Central" "Repository dipendenze" "External"

        student -> sbfs "Clona, esegue, modifica"
        student -> github "Legge docs su Pages"
        contributor -> github "Apre PR"
        sbfs -> maven "Scarica dipendenze"

        api -> db "Legge e scrive" "JDBC / JPA"
    }

    views {
        systemContext sbfs {
            include *
            autolayout lr
        }

        container sbfs {
            include *
            autolayout lr
        }

        styles {
            element "Person" {
                shape Person
                background #08427b
                color #ffffff
            }
            element "Database" {
                shape Cylinder
            }
            element "External" {
                background #999999
            }
        }
    }
}
