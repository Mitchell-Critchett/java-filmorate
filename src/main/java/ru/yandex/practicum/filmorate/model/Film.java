
package ru.yandex.practicum.filmorate.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class Film {
    private int id;

    @NotBlank(message = "Название фильма не может быть пустым")
    private String name;

    @Size(max = 200, message = "Описание не может быть длиннее 200 символов")
    private String description;

    @NotNull(message = "Дата релиза не может быть пустой")
    private LocalDate releaseDate;

    @Positive(message = "Продолжительность должна быть положительным числом")
    private int duration;

    @AssertTrue(message = "Дата релиза не может быть раньше 28 декабря 1895 года")
    @JsonIgnore
    public boolean isReleaseDateValid() {
        return releaseDate == null ||
                !releaseDate.isBefore(LocalDate.of(1895, 12, 28));
    }
}
