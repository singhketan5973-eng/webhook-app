package com.bajaj.webhookapp.service;

import com.bajaj.webhookapp.model.RequestBody;
import com.bajaj.webhookapp.model.ResponseBody;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    public void executeFlow() {

        RestTemplate restTemplate = new RestTemplate();

        RequestBody request = new RequestBody();
        request.setName("Ketan Singh");
        request.setRegNo("ADT23SOCB0513");
        request.setEmail("singhketan5973@gmail.com");

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        ResponseEntity<ResponseBody> response =
                restTemplate.postForEntity(url, request, ResponseBody.class);

        String webhookUrl = response.getBody().getWebhook();
        String token = response.getBody().getAccessToken();

        System.out.println("Webhook: " + webhookUrl);
        System.out.println("Token: " + token);


        String finalQuery = "SELECT p.AMOUNT AS SALARY, CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, d.DEPARTMENT_NAME FROM PAYMENTS p JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID WHERE DAY(p.PAYMENT_TIME) != 1 AND p.AMOUNT = (SELECT MAX(AMOUNT) FROM PAYMENTS WHERE DAY(PAYMENT_TIME) != 1)";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String body = "{ \"finalQuery\": \"" + finalQuery + "\" }";

        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        restTemplate.postForEntity(webhookUrl, entity, String.class);
    }
}