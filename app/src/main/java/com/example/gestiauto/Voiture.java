package com.example.gestiauto;

public class Voiture {


    private  int idvoit;
private String nom;
private String datenais;
private String photo;
public Voiture (){}
public Voiture (int idvoit, String nom, String datenais, String photo){
    this.idvoit=idvoit;
    this.nom=nom;
    this.datenais=datenais;
    this.photo=photo;
}

//Setter
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setIdvoit(int idvoit) {
        this.idvoit = idvoit;
    }

    public void setDatenais(String datenais) {
        this.datenais = datenais;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
//getter
    public int getIdvoit() {
        return idvoit;
    }

    public String getNom() {
        return nom;
    }

    public String getDatenais() {
        return datenais;
    }

    public String getPhoto() {
        return photo;
    }
}


