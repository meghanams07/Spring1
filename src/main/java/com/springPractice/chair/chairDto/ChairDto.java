package com.springPractice.chair.chairDto;

import lombok.Data;

@Data
public class ChairDto {
    private int id;
    private String companyName;
    private String type;

    public void sit(){
        System.out.println("We can use chair to sit.");
    }
}
