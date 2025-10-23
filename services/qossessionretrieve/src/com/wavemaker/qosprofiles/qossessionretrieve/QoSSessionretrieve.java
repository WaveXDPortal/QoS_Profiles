/*Copyright (c) 2022-2023 wavemaker.com All Rights Reserved.This software is the confidential and proprietary information of wavemaker.com You shall not disclose such Confidential Information and shall use it only in accordance with the terms of the source code license agreement you entered into with wavemaker.com*/
package com.wavemaker.qosprofiles.qossessionretrieve;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;


import com.wavemaker.runtime.security.SecurityService;
import com.wavemaker.runtime.service.annotations.ExposeToClient;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Value;

import javax.net.ssl.SSLContext;
import java.net.http.HttpClient;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.JsonNode;

import com.wavemaker.exceptions.ApiRequestException;
import com.wavemaker.utils.BaseService;
import com.wavemaker.utils.StandardResponse;

//import com.wavemaker.qosprofiles.qossessionretrieve.model.*;

/**
 * This is a singleton class with all its public methods exposed as REST APIs via generated controller class.
 * To avoid exposing an API for a particular public method, annotate it with @HideFromClient.
 *
 * Method names will play a major role in defining the Http Method for the generated APIs. For example, a method name
 * that starts with delete/remove, will make the API exposed as Http Method "DELETE".
 *
 * Method Parameters of type primitives (including java.lang.String) will be exposed as Query Parameters &
 * Complex Types/Objects will become part of the Request body in the generated API.
 *
 * NOTE: We do not recommend using method overloading on client exposed methods.
 */
@ExposeToClient
public class QoSSessionretrieve extends BaseService{

    private static final Logger logger = LoggerFactory.getLogger(QoSSessionretrieve.class);

    @Autowired
    private SecurityService securityService;

    @Value("${app.environment.api_uri}")
    private String api_uri_monteyBank;
    @Value("${app.environment.api_uri_nac}")
    private String api_uri_nac;
    @Value("${app.environment.X-RapidAPI-Host}")
    private String X_RapidAPI_Host;
    @Value("${app.environment.X-RapidAPI-Key}")
    private String X_RapidAPI_Key;

    /**
     * This is sample java operation that accepts an input from the caller and responds with "Hello".
     *
     * SecurityService that is Autowired will provide access to the security context of the caller. It has methods like isAuthenticated(),
     * getUserName() and getUserId() etc which returns the information based on the caller context.
     *
     * Methods in this class can declare HttpServletRequest, HttpServletResponse as input parameters to access the
     * caller's request/response objects respectively. These parameters will be injected when request is made (during API invocation).
     */
    public String sampleJavaOperation(String name, HttpServletRequest request) {
        logger.debug("Starting sample operation with request url " + request.getRequestURL().toString());
        
        String result = null;
        if (securityService.isAuthenticated()) {
            result = "Hello " + name + ", You are logged in as "+  securityService.getLoggedInUser().getUserName();
        } else {
            result = "Hello " + name + ", You are not authenticated yet!";
        }
        logger.debug("Returning {}", result);
        return result;
    }
    public ResponseEntity<StandardResponse> callQoSRetrieveSessionsMonteybank(JsonNode jsonNode,HttpServletRequest request){
        logger.info("callQoSRetrieveSessionsMonteybank  method started"+request.getRequestURL().toString());

        String api_URI=api_uri_monteyBank;
        logger.info("uri"+api_URI);
        String api_HOST="";
        String apiKey="";
       
        String methodType="POST";
         try{
            SSLContext sslContext = createSSL();
            HttpClient httpClientSSL = createHttpClient(sslContext);
            Map<String,String> headerMap=new HashMap<String,String>();
            
            JsonNode apiresponceNode= callApi(api_URI, api_HOST,httpClientSSL, methodType,apiKey, headerMap,jsonNode);
            

                logger.info("callQoSRetrieveSessionsMonteybank  method ended"+request.getRequestURL().toString());
                return ResponseEntity.ok(new StandardResponse("success", "200", apiresponceNode));
           
           // return ResponseEntity.ok(new StandardResponse("success", " verified", apiresponceNode));
            
        } catch (Exception e) {
            return handleException(e);
        }
    }
    public ResponseEntity<StandardResponse> callQoSRetrieveSessionsNAC(JsonNode jsonNode,HttpServletRequest request){
        logger.info("callQoSRetrieveSessionsMonteybank  method started"+request.getRequestURL().toString());

        String api_URI=api_uri_nac;
        logger.info("uri"+api_URI);
        String api_HOST="";
        String apiKey="";
        
       
        String methodType="POST";
         try{
            SSLContext sslContext = createSSL();
            HttpClient httpClientSSL = createHttpClient(sslContext);
            Map<String,String> headerMap=new HashMap<String,String>();
            headerMap.put("X-RapidAPI-Host",X_RapidAPI_Host);
            headerMap.put("X-RapidAPI-Key",X_RapidAPI_Key);
            JsonNode apiresponceNode= callApi(api_URI, api_HOST,httpClientSSL, methodType,apiKey, headerMap,jsonNode);
            

                logger.info("callQoSRetrieveSessionsMonteybank  method ended"+request.getRequestURL().toString());
                return ResponseEntity.ok(new StandardResponse("success", "200", apiresponceNode));
           
           // return ResponseEntity.ok(new StandardResponse("success", " verified", apiresponceNode));
            
        } catch (Exception e) {
            return handleException(e);
        }
    }
    
    private ResponseEntity<StandardResponse> handleException(Exception e) {
        logger.error("Error occurred: {}", e.getMessage());
        if (e instanceof ApiRequestException) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new StandardResponse("error", e.getMessage(), null));
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new StandardResponse("error", "Unexpected error occurred", null));
    }

}
