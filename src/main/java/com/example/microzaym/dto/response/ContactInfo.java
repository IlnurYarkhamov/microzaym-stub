package com.example.microzaym.dto.response;

import java.util.List;

public class ContactInfo {

    private String name;
    private List<String> telecom;

    public ContactInfo(String name, List<String> telecom) {
        this.name = name;
        this.telecom = telecom;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getTelecom() {
        return telecom;
    }

    public void setTelecom(List<String> telecom) {
        this.telecom = telecom;
    }
}
