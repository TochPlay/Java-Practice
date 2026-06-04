package com.example.supplychain.dto;

public class SupplierDto {

    private Long id;
    private String name;
    private String contactEmail;
    private String phone;

    public SupplierDto() {
    }

    public SupplierDto(Long id,
                       String name,
                       String contactEmail,
                       String phone) {

        this.id = id;
        this.name = name;
        this.contactEmail = contactEmail;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}