package com.example.zaglushka.controller;

import com.example.zaglushka.model.RequestDTO;
import com.example.zaglushka.model.ResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



import java.math.BigDecimal;

import static java.lang.Math.*;

@RestController
public class MainController {


    private Logger log = LoggerFactory.getLogger(MainController.class);

    ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Object postBalances(@RequestBody RequestDTO requestDTO){

        try {
            String clientId = requestDTO.getClientId();
            char firstDigit = clientId.charAt(0);
            BigDecimal maxlimit;
            String currensy;
            BigDecimal balance;
            String rqUID = requestDTO.getRqUID();
            if (firstDigit == '8')
            {
                maxlimit = new BigDecimal(2000);
                currensy = "US";
                balance = new BigDecimal(Math.random()*2000);
            }
            else if (firstDigit =='9')
            {
                maxlimit= new BigDecimal(1000);
                currensy = "EU";
                balance = new BigDecimal(Math.random()*1000);
            }
            else
            {
                maxlimit = new BigDecimal(10000);
                currensy = "RUB";
                balance = new BigDecimal(Math.random()*10000);
            }
            ResponseDTO responseDTO = new ResponseDTO();
            responseDTO.setRqUID(requestDTO.getRqUID());
            responseDTO.setClientId(requestDTO.getClientId());
            responseDTO.setAccount(requestDTO.getAccount());
            responseDTO.setCurrency(currensy);
            responseDTO.setBalance(balance);
            responseDTO.setMaxLimit(maxlimit);

            //ResponseDTO responseDTO1 = new ResponseDTO(
                    //rqUID,
                    //clientId,
                    //requestDTO.getAccount(),
                    //"RUB",
                    //new BigDecimal(777),
                    //maxlimit);

            log.error("********** RequestDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
            log.error("********** ResponseDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));
            return responseDTO;





        } catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


}
