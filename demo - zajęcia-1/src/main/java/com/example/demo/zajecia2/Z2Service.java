package com.example.demo.zajecia2;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Z2Service {
    private final Z2Repository z2Repository;

    public Z2Service(Z2Repository z2Repository){
        this.z2Repository = z2Repository;
    }

    public Z2 stworz(Z2 uzytkownik){
        uzytkownik.setId(null);//JAKBY KTOŚ PODAŁ TO SIE ZERUJE
        return z2Repository.save(uzytkownik);
    }

    public List<Z2> wypiszTabele(){
        return z2Repository.findAll();
    }

    public List<Z2> znajdzPoImieniu(String name){
        return z2Repository.findByName(name);
    }

    public String usun(Long id){
        Z2 uzyt = z2Repository.findById(id).orElseThrow();
        z2Repository.deleteById(id);
        return "Usunięto użytkownika " + uzyt.getName();
    }

    public Z2 zmienPoId(Long id, Z2 nowy){
        Z2 stary = z2Repository.findById(id).orElseThrow();

        stary.setName(nowy.getName());
        stary.setLastname(nowy.getLastname());

        return z2Repository.save(stary);
    }
}
