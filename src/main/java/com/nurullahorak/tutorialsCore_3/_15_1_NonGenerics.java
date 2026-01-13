package com.nurullahorak.tutorialsCore_3;

import com.nurullahorak.SpecialColor;

public class _15_1_NonGenerics {

    //Field
    private String userName;
    private String password;

    //GETTER and SETTER
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    //PSVM
    static void main() {
        _15_1_NonGenerics nonGenerics = new _15_1_NonGenerics();
        nonGenerics.setUserName("NurullahOrak");
        // nonGenerics.setUserName(12); Veremzsin
        System.out.println(SpecialColor.YELLOW + nonGenerics.getUserName() + SpecialColor.RESET);

    }
}
