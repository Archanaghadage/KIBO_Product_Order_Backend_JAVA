package com.jsp.rest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.kibocommerce.sdk.common.ApiCredentials;
import com.kibocommerce.sdk.common.KiboConfiguration;

@Configuration
public class KiboConfig {

    @Bean
    public KiboConfiguration getConfiguration() {
		KiboConfiguration config = KiboConfiguration.builder().withTenantId(52669).withSiteId(77850)
				.withCredentials(ApiCredentials.builder().setClientId("IgDev.0110.1.0.0.Release")
						.setClientSecret("aaad2c5cea684e868ae5788a0a76d087").build())
				.withTenantHost("t52669.sandbox.mozu.com").withHomeHost("home.mozu.com").build();

		return config;

	}

}

//@Configuration
//public class KiboConfig {
//	 @Bean
//		public KiboConfiguration getConfiguration() {
//			KiboConfiguration config =  KiboConfiguration.builder()
//					.withTenantId(52670)
//					.withSiteId(77847)
//					.withCredentials(
//							ApiCredentials.builder().setClientId("1908")
//							.setClientSecret("db56ada674e74352aa5154b0de3f745d").build())
//					.withTenantHost("t52670.sandbox.mozu.com")
//					.withHomeHost("home.mozu.com")
//					.build();
//			return config;
//		}
// 
//}