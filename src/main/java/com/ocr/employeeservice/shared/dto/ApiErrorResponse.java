package com.ocr.employeeservice.shared.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ApiErrorResponse(LocalDateTime timestamp, Integer status, String error, String message, String path,
		List<String> details) {

}
