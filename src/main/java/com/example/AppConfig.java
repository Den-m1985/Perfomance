package com.example;

import org.springframework.context.annotation.Configuration;

// CommonsRequestLoggingFilter удалён: логирование тела каждого запроса
// давало огромный оверхед при высокой нагрузке (чтение body + строки лога на каждый запрос).
@Configuration
public class AppConfig {
}
