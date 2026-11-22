package com.example.demo.zajecia1;

//@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

//    public String sayHello(){
//        final String name = userRepository.getName();
//
//        return "Siema, " + name;
//    }

    public String getDiscountPrice(double price){
        double discountPercent = userRepository.getDiscountPercent();
        double discount = price * (discountPercent/100);

        return "Cena po rabacie: " + (price - discount);
    }
}
