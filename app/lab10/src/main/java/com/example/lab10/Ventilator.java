package com.example.lab10;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "ventilatoare")
public class Ventilator implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String marca;
    private int viteza;
    private double putereConsumata;
    private boolean areOscilatie;
    private boolean estePornit;

    public Ventilator(String marca, int viteza, double putereConsumata, boolean areOscilatie, boolean estePornit) {
        this.marca = marca;
        this.viteza = viteza;
        this.putereConsumata = putereConsumata;
        this.areOscilatie = areOscilatie;
        this.estePornit = estePornit;
    }

    @Override
    public String toString() {
        return "Ventilator{" +
                "marca='" + marca + '\'' +
                ", viteza=" + viteza +
                ", putereConsumata=" + putereConsumata +
                ", areOscilatie=" + areOscilatie +
                ", estePornit=" + estePornit +
                '}';
    }

    @Ignore
    protected Ventilator(Parcel in) {
        id = in.readInt();
        marca = in.readString();
        viteza = in.readInt();
        putereConsumata = in.readDouble();
        areOscilatie = in.readByte() != 0;
        estePornit = in.readByte() != 0;
    }

    public static final Creator<Ventilator> CREATOR = new Creator<Ventilator>() {
        @Override
        public Ventilator createFromParcel(Parcel in) {
            return new Ventilator(in);
        }

        @Override
        public Ventilator[] newArray(int size) {
            return new Ventilator[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(marca);
        dest.writeInt(viteza);
        dest.writeDouble(putereConsumata);
        dest.writeByte((byte) (areOscilatie ? 1 : 0));
        dest.writeByte((byte) (estePornit ? 1 : 0));
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public int getViteza() {
        return viteza;
    }

    public void setEstePornit(boolean estePornit) {
        this.estePornit = estePornit;
    }

    public void setAreOscilatie(boolean areOscilatie) {
        this.areOscilatie = areOscilatie;
    }

    public void setPutereConsumata(double putereConsumata) {
        this.putereConsumata = putereConsumata;
    }

    public void setViteza(int viteza) {
        this.viteza = viteza;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPutereConsumata() {
        return putereConsumata;
    }

    public boolean getAreOscilatie() {
        return areOscilatie;
    }

    public boolean getEstePornit() {
        return estePornit;
    }
}