package com.Savior.controller;

import com.Savior.entity.Registration;
import com.Savior.payload.RegistrationDto;
import com.Savior.service.SaviorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/savior")

public class SaviorController {
    @Autowired
    private SaviorService saviorService;

    public SaviorController(SaviorService saviorService) {
        this.saviorService = saviorService;
    }

    @GetMapping
    public ResponseEntity < List <Registration> >getAllRegistrations(){
        List<Registration> registrations = saviorService.getRegistrations();
        return new ResponseEntity<>(registrations , HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity <RegistrationDto> createAllRegistrations(@RequestBody RegistrationDto registrationDto){
        RegistrationDto dto = saviorService.createRegistrations(registrationDto);
        return new ResponseEntity<>(dto , HttpStatus.CREATED);

    }
    @DeleteMapping
    public ResponseEntity <String> deleteAllRegistrations(@RequestParam long id){
        saviorService.deleteRegistrations(id);
        return new ResponseEntity<>("Deleted" ,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity <Registration> updateAllRegistrations(@PathVariable long id ,
                                                                @RequestBody Registration registration ){
        Registration registration1 = saviorService.updateRegistrations(registration, id);
        return new ResponseEntity<>(registration1 , HttpStatus.OK);
    }


}
