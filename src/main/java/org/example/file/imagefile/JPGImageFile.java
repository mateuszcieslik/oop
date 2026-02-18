package org.example.file.imagefile;

public class JPGImageFile extends AbstarctImageFile  {

    private int compression;

    public JPGImageFile(String name, int size, int compression){
        super(name, size);
        this.compression = compression;
    }

    public int getCompression() {
        return compression;
    }

    public void displayImage(){
        System.out.println("Display image");
    }

}
