package com.luminor.qa.e2e.common;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@Component
@RequiredArgsConstructor
public class SharedStepContext {

	private String firstTitle;
	private String actorName;
}