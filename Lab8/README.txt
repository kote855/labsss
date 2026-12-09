Лабораторная работа №8 — Spring Boot + Spring Security
=======================================================

Студенческое веб-приложение (Spring Boot 2.7.18, Java 17), доработанное
аутентификацией и авторизацией на базе Spring Security.

Состав проекта
--------------
- pom.xml                       — Maven-конфигурация (Spring Web, Thymeleaf, Data JPA,
                                  Security, Validation, H2, Lombok)
- src/main/java/ru/pokul/MyUiRestDbServiceLr8
    - entity/User.java, Role.java — сущности, связь @ManyToMany (таблица users_roles)
    - entity/Student.java         — сущность студента (из предыдущих ЛР)
    - repository/                 — RoleRepository, StudentRepository, UserRepository
    - dto/UserDto.java            — DTO регистрации с валидацией @NotEmpty/@Email
    - service/                    — UserService/UserServiceImpl, CustomUserDetailsService
    - config/MvcConfig.java       — регистрация главной страницы
    - config/SpringSecurity.java  — конфигурация безопасности (форма входа, роли, BCrypt)
    - controller/                 — AuthController (login/register/users), StudentController (CRUD)
- src/main/resources/templates  — Thymeleaf-шаблоны (login, register, users, index, list, add)
- testdb/students.mv.db         — база H2 с тестовыми данными

Сборка и запуск
---------------
1) mvn package
2) java -jar target/MyUiRestDbServiceLr8-0.0.1-SNAPSHOT.jar
3) Открыть http://localhost:8080/

Примечание: при самом первом запуске на пустой базе в application.properties
используйте spring.jpa.hibernate.ddl-auto=create; после первого запуска
переключите параметр на update (в поставляемом виде уже установлено update,
в testdb/ лежит база после первого запуска).

Тестовые пользователи
---------------------
- ivan.petrov@urfu.ru / admin123  (роль ROLE_ADMIN)
- maria.ivanova@urfu.ru / user123 (роль ROLE_ADMIN)

Маршруты
--------
Публичные: /, /index, /login, /register, /h2-console/**
Авторизованные: /list, /addStudentForm, /saveStudent, /showUpdateForm, /deleteStudent
Только ROLE_ADMIN: /users
Выход: /logout -> /login?logout
