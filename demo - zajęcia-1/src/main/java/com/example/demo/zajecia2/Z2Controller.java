package com.example.demo.zajecia2;

import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
@RequestMapping("/z2")
public class Z2Controller {
    private final Z2Service z2Service;

    public Z2Controller(Z2Service z2Service){
        this.z2Service = z2Service;
    }

    @PostMapping
    public Z2 stworz(@RequestBody Z2 uzytkownik){
        return z2Service.stworz(uzytkownik);
    }

    @GetMapping("/all")
    public List<Z2> wypiszTabele(){
        return z2Service.wypiszTabele();
    }

    @GetMapping
    public List<Z2> znajdzPoImieniu(@RequestParam String name){
        return z2Service.znajdzPoImieniu(name);
    }

    @DeleteMapping("/{id}")
    public String usun(@PathVariable Long id){
        return z2Service.usun(id);
    }

    @PutMapping("/{id}")
    public Z2 zmienPoId(@PathVariable Long id, @RequestBody Z2 nowy){
        return z2Service.zmienPoId(id, nowy);
    }

    //DLA CREATE @RequestBody
    //DLA READ @PathVariable JAK PO ID @RequestParam JAK PO CZYM INNYM A NIC JAK WSZYSTKIE
    //DLA UPDATE @PathVariable I @RequestBody
    //DLA DELETE @PathVariable
}
