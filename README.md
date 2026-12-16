# Smart Food Ordering System

Spring Boot project demonstrating Spring Core concepts and Dependency Injection (`@Component`, `@Autowired`, `@Primary`, `@Qualifier`, `@Lazy`, `@ComponentScan`, `@RestController`, `@GetMapping`).

## How to Run in IntelliJ IDEA
1. Extract `SmartFoodOrdering.zip`.
2. Open IntelliJ IDEA -> **File** -> **Open** -> select the `SmartFoodOrdering` folder (or its `pom.xml` -> **Open as Project**).
3. Wait for Maven to download dependencies.
4. Run `SmartFoodOrderingApplication.java`.

## API Endpoints
- `GET http://localhost:8080/food/default`
- `GET http://localhost:8080/food/veg`
- `GET http://localhost:8080/food/nonveg`
- `GET http://localhost:8080/food/recommendation`
