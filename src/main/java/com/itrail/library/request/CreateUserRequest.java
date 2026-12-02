package com.itrail.library.request;

import java.util.Set;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Запрос на создание пользователя")
public record CreateUserRequest(
    @Schema(description = "Логин",    example = "ADMIN")
    @NotBlank(message = "Логин не может быть пустым!")
    @Size(min = 6, message = "Длина логина должна быть не меньше 6 символов!") String login,

    @Schema(description = "Пароль",   example = "ADMIN2324")
    @NotBlank(message = "Пароль не может быть пустым!")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-zа-яё])(?=.*[A-ZА-ЯЁ])(?=.*[@#$%^&+=])(?=\\S+$).{12,}$",
             message = "Неверный формат пароля! Минимум 12 символов, буква верхнего и нижнего регистра, цифра и спец. символ (@#$%^&+=)") String password,

    @Schema(description = "Фамилия",  example = "ADMIN1")
    @NotBlank(message = "Фамилия не может быть пустой!") String lastName,

    @Schema(description = "Имя",      example = "ADMIN2")
    @NotBlank(message = "Имя не может быть пустым!") String firstName,

    @Schema(description = "Отчество", example = "ADMIN3") String middleName,

    @Schema(description = "Почта",    example = "ADMIN@mail.com")
    @NotBlank(message = "Почта не может быть пустой!")
    @Email(regexp = "^[\\w-\\.]+@[\\w-]+\\.[a-zA-Z]{2,4}$", message = "Неверный формат электронной почты!") String email,

    @Schema(description = "Телефон",  example = "+375295734564")
    @NotBlank(message = "Телефон не может быть пустым!")
    @Pattern(regexp = "^\\+?[0-9()\\- ]{9,20}$", message = "Неверный формат номера телефона!") String phone,

    @Schema(description = "Роли пользователя",
            example = "[\"ADMIN\", \"USER\"]",  
            type = "array" )
    @NotEmpty(message = "Должна быть указана хотя бы одна роль!") Set<String> roles
) {}
