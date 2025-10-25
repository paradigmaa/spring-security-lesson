package spring_security.lesson.spring_security.users.dto;

import java.time.LocalDateTime;

public class ServerErrorDto {
    private String message;

    private String detailMessage;

    private LocalDateTime localDateTime;

    public ServerErrorDto(String message, String detailMessage, LocalDateTime localDateTime) {
        this.message = message;
        this.detailMessage = detailMessage;
        this.localDateTime = localDateTime;
    }
}
