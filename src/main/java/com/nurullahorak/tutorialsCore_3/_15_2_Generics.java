package com.nurullahorak.tutorialsCore_3;

import com.nurullahorak.SpecialColor;
import com.sun.source.doctree.EscapeTree;

public class _15_2_Generics<T> {

    //Field
    private T userName;
    private String password;

    //METHOD
    public <A> void printData(A data) {
        System.out.println(data);
    }


    //GETTER and SETTER
    public T getUserName() {
        return userName;
    }

    public void setUserName(T userName) {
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
        _15_2_Generics okGenerics = new _15_2_Generics();
        okGenerics.setUserName("NurullahOrak");
        okGenerics.setUserName(12);
        System.out.println(SpecialColor.YELLOW + okGenerics.getUserName() + SpecialColor.RESET);

        okGenerics.setUserName(true);
        System.out.println(okGenerics.getUserName());

    }
}
