package com.luminor.qa.e2e.config;

import com.codeborne.selenide.Configuration;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;


@Data
@NoArgsConstructor
@AllArgsConstructor
@ConfigurationProperties(prefix = "selenide")
@org.springframework.context.annotation.Configuration
public class SelenideConfig {
	private String browser;
	private String browserSize;
	private Boolean headless;
	private Long timeout;
	private Long pageLoadTimeout;
	private Boolean screenshots;
	private String reportsFolder;
	private Boolean savePageSource;
	private Boolean reopenBrowserOnFail;

	@PostConstruct
	public void configureSelenide() {
		Configuration.browser = browser;
		Configuration.browserSize = browserSize;
		Configuration.headless = headless;
		Configuration.timeout = timeout;
		Configuration.pageLoadTimeout = pageLoadTimeout;
		Configuration.screenshots = screenshots;
		Configuration.reportsFolder = reportsFolder;
		Configuration.savePageSource = savePageSource;
		Configuration.reopenBrowserOnFail = reopenBrowserOnFail;
	}
}