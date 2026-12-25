package com.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

// CommonsRequestLoggingFilter удалён: логирование тела каждого запроса
// давало огромный оверхед при высокой нагрузке (чтение body + строки лога на каждый запрос).

// Включаем стабильную сериализацию Page через PagedModel (VIA_DTO).
// Без этого Spring Data пишет WARN о нестабильной JSON-структуре PageImpl
// и не гарантирует формат ответа GET /users/{userId}/measurements.
@EnableSpringDataWebSupport(pageSerializationMode = EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO)
@Configuration
public class AppConfig {
}
