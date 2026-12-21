
package com.shuvora.config;

import io.netty.channel.ChannelOption;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder) {

        HttpClient httpClient = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
                .responseTimeout(Duration.ofSeconds(10));

        return builder
                .clientConnector(
                        new ReactorClientHttpConnector(httpClient)
                )
                .build();
    }
}


/*
====================================================================
                  WEBCLIENTCONFIG.JAVA - NOTES
====================================================================

1. PACKAGE DECLARATION
----------------------
package com.shuvora.config;

- Defines the package of this class.
- Keeps configuration classes organized.
- This class manages WebClient configuration.


2. IMPORT STATEMENTS
--------------------

ChannelOption:
- Provided by Netty.
- Used to configure network connection options.
- Here, it configures the connection timeout.

Bean:
- Registers the returned object as a Spring-managed bean.
- Makes it available for dependency injection.

Configuration:
- Marks this class as a Spring configuration class.
- Spring processes its bean definitions.

ReactorClientHttpConnector:
- Connects Spring WebClient with Reactor Netty HttpClient.
- Allows WebClient to use the customized HTTP client.

WebClient:
- Spring's non-blocking HTTP client.
- Used to communicate with external APIs and services.
- Supports reactive types such as Mono and Flux.

HttpClient:
- Reactor Netty HTTP client.
- Handles the underlying HTTP communication.
- Provides network timeout configuration.

Duration:
- Java class representing a time duration.
- Used to define timeout values in seconds, minutes, etc.


3. @Configuration
-----------------
- Marks this class as a Spring configuration class.
- Spring identifies and processes its bean methods.
- Used to define application-level configurations.


4. @Bean
--------
@Bean
public WebClient webClient(WebClient.Builder builder)

- Registers the returned WebClient object in the Spring IoC
  container.
- Spring manages its lifecycle.
- Other classes can inject this WebClient.

WebClient.Builder:
- Used to customize and construct WebClient objects.
- Spring Boot can provide this builder through auto-configuration.
- Spring injects it into this method.


5. HTTP CLIENT CREATION
-----------------------

HttpClient httpClient = HttpClient.create();

- Creates a Reactor Netty HttpClient instance.
- This client handles the underlying HTTP communication.
- We configure its timeout settings before using it.


6. CONNECTION TIMEOUT
---------------------

.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)

ChannelOption.CONNECT_TIMEOUT_MILLIS:
- Netty option that configures the connection timeout.

5000:
- Timeout value in milliseconds.
- 5000 milliseconds = 5 seconds.

Purpose:
- Limits the time allowed to establish a connection with
  an external server.
- Prevents connection attempts from waiting indefinitely.


7. RESPONSE TIMEOUT
-------------------

.responseTimeout(Duration.ofSeconds(10));

responseTimeout():
- Configures the maximum permitted interval between network
  response reads.

Duration.ofSeconds(10):
- Sets the response-read timeout to 10 seconds.

Purpose:
- Helps handle external services that respond slowly.
- A timeout can occur if the configured response-read interval
  is exceeded.

IMPORTANT:
- This is not necessarily a total timeout for the entire request.
- It is different from connection timeout.


8. CLIENT CONNECTOR
-------------------

.clientConnector(
    new ReactorClientHttpConnector(httpClient)
)

ReactorClientHttpConnector:
- Connects Spring WebClient with Reactor Netty HttpClient.

httpClient:
- Passes the customized HTTP client.
- Includes the connection and response timeout settings.

Purpose:
- Makes WebClient use our configured Reactor Netty client.


9. BUILD METHOD
---------------

.build();

- Builds the final WebClient instance.
- Returns the configured WebClient object.
- Spring registers it as a bean because the method has @Bean.


10. PRACTICAL USAGE IN SHUVORA
------------------------------

Example: Calling an external product API.

WebClient webClient;

Mono<String> response = webClient
        .get()
        .uri("https://api.example.com/products")
        .retrieve()
        .bodyToMono(String.class);

Explanation:

get():
- Sends an HTTP GET request.

uri():
- Specifies the external API endpoint.

retrieve():
- Retrieves the HTTP response.

bodyToMono():
- Converts the response body into a Mono<String>.

Mono:
- Represents an asynchronous result containing zero or one item.

Flux:
- Represents an asynchronous sequence containing zero or
  multiple items.


11. POSSIBLE USE CASES IN SHUVORA
---------------------------------

1. Payment Gateway Integration
   - Communicate with Razorpay or other payment providers.

2. External API Integration
   - Fetch information from third-party services.

3. Microservices Communication
   - Communicate with other backend services.

4. Non-blocking HTTP Requests
   - Perform asynchronous communication.

5. Timeout Management
   - Handle slow or unavailable external services.


12. COMPLETE EXECUTION FLOW
---------------------------

Application Starts
       |
       v
Spring Finds @Configuration
       |
       v
Spring Calls webClient() Bean Method
       |
       v
WebClient.Builder Is Injected
       |
       v
HttpClient.create()
       |
       v
Configure Connection Timeout (5 Seconds)
       |
       v
Configure Response Timeout (10 Seconds)
       |
       v
Create ReactorClientHttpConnector
       |
       v
Attach Connector to WebClient.Builder
       |
       v
builder.build()
       |
       v
WebClient Bean Registered in Spring
       |
       v
Other Classes Inject WebClient


====================================================================
                         END OF NOTES
====================================================================
*/
