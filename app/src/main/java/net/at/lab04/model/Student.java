package net.at.lab04.model;

public class Student {

    private String name = "";
    private int skipped = 0;
    private int labs = 0;

    public Student(String name, int skipped, int labs) {
        this.name = name;
        this.skipped = skipped;
        this.labs = labs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSkipped() {
        return skipped;
    }

    public void setSkipped(int skipped) {
        this.skipped = skipped;
    }

    public int getLabs() {
        return labs;
    }

    public void setLabs(int labs) {
        this.labs = labs;
    }
}
