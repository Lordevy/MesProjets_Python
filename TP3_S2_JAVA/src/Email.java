
import java.io.*;
import java.util.*;

public class Email extends Cordonnee {
    private String adresseMail;


    public Email(String adresseMail) {
        this.adresseMail = adresseMail;
    }

    @Override
    public String recapitule() {
        return "Email : " + adresseMail;
    }

}