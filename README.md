# ZAAWANSOWANE PROGRAMOWANIE OBIEKTOWE - LAB4

### Temat: IMPLEMENTACJA USŁUGI SIECIOWEJ TYPU REST Z WYKORZYSTANIEM SPRING BOOT, JPA I POSTGRESQL

---

### 1. Cel zadania
Celem laboratorium była implementacja wielowarstwowej usługi sieciowej typu REST API służącej do zarządzania projektami, zadaniami oraz studentami. System opiera się na frameworku Spring Boot i wykorzystuje relacyjną bazę danych PostgreSQL do trwałego przechowywania informacji, zapewniając pełną funkcjonalność operacji CRUD oraz mechanizmy stronicowania i wyszukiwania.

### 2. Opis implementacji

#### 2.1. Architektura rozwiązania
Projekt został zaprojektowany w podziale na logiczne warstwy, co zapewnia separację odpowiedzialności i ułatwia testowanie:
- **Warstwa Modelu (Entity)**: Klasy encyjne (`Projekt`, `Zadanie`, `Student`) odwzorowujące strukturę bazy danych za pomocą adnotacji JPA. Wykorzystano bibliotekę **Lombok** do automatycznej generacji getterów, setterów oraz wzorca **Builder**.
- **Warstwa Persystencji (Repository)**: Interfejsy dziedziczące po `JpaRepository`, wykorzystujące Spring Data JPA do automatycznego generowania zapytań SQL oraz obsługi stronicowania (`Pageable`).
- **Warstwa Logiki Biznesowej (Service)**: Serwisy (`ProjektServiceImpl`) hermetyzowane interfejsami, zarządzające transakcjami (`@Transactional`) oraz wstrzykiwaniem zależności.
- **Warstwa Prezentacji (Controller)**: REST-owe kontrolery (`ProjektRestController`) obsługujące żądania HTTP, mapujące obiekty na format JSON i wykorzystujące adnotacje walidacyjne (`@Valid`).

#### 2.2. Technologie i Mechanizmy
W procesie implementacji wykorzystano kluczowe mechanizmy frameworku Spring:
- **Spring Security**: Zabezpieczenie punktów końcowych za pomocą Basic Authentication.
- **Wirtualne Wątki**: Konfiguracja `spring.threads.virtual.enabled`, zwiększająca wydajność obsługi żądań blokujących.
- **Audytowanie JPA**: Automatyczne wypełnianie dat utworzenia i modyfikacji za pomocą `@CreatedDate` i `@LastModifiedDate`.
- **OpenAPI/Swagger**: Automatyczna generacja dokumentacji API i interfejsu testowego.
- **Logback**: Zaawansowany mechanizm logowania zdarzeń z rotacją plików i archiwizacją.

#### 2.3. Testowanie i Walidacja
- **Automatyczna Walidacja**: Wykorzystanie adnotacji `jakarta.validation` do sprawdzania poprawności danych wejściowych bezpośrednio w modelu.
- **Testy Integracyjne**: Wykorzystanie `MockMVC` i `@WebMvcTest` do weryfikacji warstwy webowej i poprawności odpowiedzi HTTP.
- **Testy Jednostkowe**: Zastosowanie biblioteki `Mockito` do testowania logiki serwisów w izolacji od bazy danych.
