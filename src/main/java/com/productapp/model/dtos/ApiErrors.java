package com.productapp.model.dtos;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;


@Component
public class ApiErrors {
	@Override
	public String toString() {
		return "ApiErrors{" +
				"timestamp=" + timestamp +
				", exception='" + exception + '\'' +
				", errorMessage='" + errorMessage + '\'' +
				", status=" + status +
				'}';
	}

	public ApiErrors() {
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	LocalDateTime timestamp;

	public ApiErrors(LocalDateTime timestamp, String exception, String errorMessage, int status) {
		this.timestamp = timestamp;
		this.exception = exception;
		this.errorMessage = errorMessage;
		this.status = status;
	}

	String exception;
	String errorMessage;
	int status;
	

}
