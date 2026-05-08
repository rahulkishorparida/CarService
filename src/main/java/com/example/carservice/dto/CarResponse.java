package com.example.carservice.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record CarResponse(

        String registrationId,
        String brand,
        BigDecimal price,
        String model,
        Instant createdAt
) {}



// | Action               | Shortcut          |
// | -------------------- | ----------------- |
// | Quick Fix            | `Ctrl + .`        |
// | Show suggestions     | `Ctrl + Space`    |
// | Go to definition     | `F12`             |
// | Go to implementation | `Ctrl + F12`      |
// | Rename variable      | `F2`              |
// | Organize imports     | `Shift + Alt + O` |
// | Format code          | `Shift + Alt + F` |
