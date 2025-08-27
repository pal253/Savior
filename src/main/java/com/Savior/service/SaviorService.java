package com.Savior.service;

import com.Savior.entity.Registration;
import com.Savior.payload.RegistrationDto;
import com.Savior.repository.RegistrationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaviorService {
    @Autowired
    private RegistrationRepository registrationRepository;
    private ModelMapper modelMapper;


    public SaviorService(RegistrationRepository registrationRepository, ModelMapper modelMapper
    ) {
        this.registrationRepository = registrationRepository;

        this.modelMapper = modelMapper;
    }
        public List <Registration> getRegistrations() {
            List<Registration> all = registrationRepository.findAll();
          return all ;


    }

    public RegistrationDto createRegistrations(RegistrationDto registrationDto) {
        Registration registration = mapToEntity(registrationDto);
        //   Registration registration = new Registration();
          //  registration.setName(registrationDto.getName());
      //  registration.setEmail(registrationDto.getEmail());
     //   registration.setMobile(registrationDto.getMobile());
        Registration saved = registrationRepository.save(registration);
        RegistrationDto registrationDto1 = mapToDto(saved);
        //RegistrationDto dto =  new RegistrationDto();
      //dto.setName(saved.getName());
       //dto.setEmail(saved.getEmail());
       //dto.setMobile(saved.getMobile());1

        return registrationDto1;
    }

    public void deleteRegistrations(long id) {
        registrationRepository.deleteById(id);
    }
    public Registration updateRegistrations(Registration registration , long id) {
        Registration registration1 = registrationRepository.findById(id).get();
        registration1.setName(registration.getName());
        registration1.setEmail(registration.getEmail());
        registration1.setMobile(registration.getMobile());
        Registration save = registrationRepository.save(registration1);
        return  save;
    }
    Registration mapToEntity(RegistrationDto dto ){
      // Registration registration = new Registration();
      //   registration.setName(dto.getName());
       //registration.setEmail(dto.getEmail());
       //registration.setMobile(dto.getMobile());
       //return registration;
        Registration map = modelMapper.map(dto, Registration.class);
        return map;

    }
    RegistrationDto mapToDto(Registration registration){
      //  RegistrationDto dto = new RegistrationDto();
     //   dto.setName(registration.getName());
       // dto.setEmail(registration.getEmail());
        //dto.setMobile(registration.getMobile());
        //return dto;
        RegistrationDto map = modelMapper.map(registration, RegistrationDto.class);
        return map;
    }



}
