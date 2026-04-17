package com.kinna.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kinna.demo.model.User;
import com.kinna.demo.model.Edmin;

import java.util.Map;
import java.util.HashMap;
import org.springframework.web.bind.annotation.RequestParam;  


@RestController
public class UserController {
    
    @GetMapping("/user")
    public Map<String, String> user(){
        Map<String, String> map = new HashMap<>();
        map.put("nama", "Nairha");
        map.put("Umur", "16");
        map.put("Kota", "Jogjakarta");
        return map;
    }

    // object = induk tipe data semua masuk
    @GetMapping("/edmin")
    public Map<String, Object> edmin(){
        Map<String, Object> map = new HashMap<>();
        map.put("nama", "Kina");
        map.put("Umur", 16);
        map.put("aktif", false);
        return map;
    }

    @GetMapping("/user/v2")
    public User userV2(){

        User user = new User();
        user.setNama("Nairha");
        user.setUmur(16);
        user.setKota("Jogjakarta");
        return user;
    }


    // Pembungkus Dua Object
    public class UserRespon{
        private User user;
        private Edmin edmin;

        public User getUser() {
            return user;
        }
        public void setUser(User user) {
            this.user = user;
        }
        public Edmin getEdmin() {
            return edmin;
        }
        public void setEdmin(Edmin edmin) {
            this.edmin = edmin;
        }
    }


    @GetMapping("/user/v3")
    public UserRespon userV3(){

        User user = new User();
        user.setNama("Nairha");
        user.setUmur(16);
        user.setKota("Jogjakarta");

        Edmin edmin = new Edmin();
        edmin.setNama("Nairha");
        edmin.setUmur(16);
        edmin.setKota("Jogjakarta");
        edmin.setAktif(true);

        UserRespon respon = new UserRespon();
        respon.setUser(user);
        respon.setEdmin(edmin);

        return respon;
    }
    
    
    

    
}
