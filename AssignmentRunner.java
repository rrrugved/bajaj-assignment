package com.example.bajaj;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;

@Component
public class AssignmentRunner implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application started, beginning the assignment process");

        // --- Step 1 & 2: Generate Webhook and get Access Token ---
        System.out.println("1. Sending POST request to generate webhook...");
        
        // IMPORTANT: Replace these with your actual details!
        RegistrationRequest registrationDetails = new RegistrationRequest(
            "rugved khumkar", 
            "112216040", 
            "112216040@ece.iiitp.ac.in" 
        );

        String generateWebhookUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        
        WebhookResponse webhookResponse = restTemplate.postForObject(
            generateWebhookUrl, 
            registrationDetails, 
            WebhookResponse.class
        );

        if (webhookResponse == null || webhookResponse.getAccessToken() == null) {
            System.err.println("Failed to get webhook response or access token. Exiting.");
            return;
        }

        String accessToken = webhookResponse.getAccessToken();
        System.out.println("Successfully received Access Token: " + accessToken);

        // --- Step 3: Solve the SQL Problem ---
        System.out.println("\n2. Determining and solving the SQL problem...");
        String finalQuery = solveSqlProblem(registrationDetails.getRegNo());
        
        if (finalQuery.equals("YOUR_SQL_QUERY_HERE")) {
            System.err.println("WARNING: SQL Query is a placeholder. Please update it!");
        } else {
            System.out.println("SQL Query has been generated.");
        }


        // --- Step 4: Submit the Solution ---
        System.out.println("\n3. Submitting the final SQL query...");
        
        String submitUrl = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
        
        // Prepare headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken); // Set JWT token

        // Prepare request body
        SolutionRequest solution = new SolutionRequest(finalQuery);

        // Create the HTTP entity
        HttpEntity<SolutionRequest> requestEntity = new HttpEntity<>(solution, headers);

        // Send the final POST request
        ResponseEntity<String> finalResponse = restTemplate.exchange(
            submitUrl,
            HttpMethod.POST,
            requestEntity,
            String.class
        );
        
        System.out.println("Submission complete!");
        System.out.println("Status Code: " + finalResponse.getStatusCode());
        System.out.println("Response Body: " + finalResponse.getBody());
    }

   
    private String solveSqlProblem(String regNo) {
       
        String numericPart = regNo.replaceAll("[^0-9]", "");
        int lastTwoDigits = Integer.parseInt(numericPart.substring(numericPart.length() - 2));

        if (lastTwoDigits % 2 != 0) {
            // ODD Number: Solve Question 1
            System.out.println("Registration number ends in ODD digits. Using Question 1.");
            
            return "SELECT * FROM your_table_for_odd_question;";
        } else {
            // EVEN Number: Solve Question 2
            System.out.println("Registration number ends in EVEN digits. Using Question 2.");
           
            return "SELECT e.EMP_ID, e.FIRST_NAME, e.LAST_NAME AS \"LAST NAME\", d.DEPARTMENT_NAME, (SELECT COUNT(*) FROM EMPLOYEE e2 WHERE e2.DEPARTMENT = e.DEPARTMENT AND e2.DOB > e.DOB) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID ORDER BY e.EMP_ID DESC;";
        }
    }
}
