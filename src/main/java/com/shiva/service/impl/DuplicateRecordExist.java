package com.shiva.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT)
public class DuplicateRecordExist extends RuntimeException {

	public DuplicateRecordExist(String message)
	{
		super(message);
	}
}
