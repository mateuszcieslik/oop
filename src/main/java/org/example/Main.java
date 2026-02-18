package org.example;

import org.example.drive.Drive;
import org.example.drive.SSDDrive;
import org.example.file.AbstractFile;
import org.example.file.File;
import org.example.file.imagefile.AbstarctImageFile;
import org.example.file.imagefile.GIFImageFile;
import org.example.file.imagefile.JPGImageFile;
import org.example.file.musicfile.MP3MusicFile;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {



        GIFImageFile gif1 = new GIFImageFile("nazwa1.gif",100);
        JPGImageFile jpg1 = new JPGImageFile("nazwa1.jpg", 200, 80);

        MP3MusicFile mp3 = new MP3MusicFile("music1",4000,"50Cent", "CandyShop", 100);
        System.out.println(mp3);

        List<File> files = new ArrayList<>();
        files.add(gif1);
        files.add(jpg1);

        for(File file : files){
            if(file instanceof JPGImageFile){
                System.out.println("This is JPG file");
            } else if (file instanceof GIFImageFile) {
                System.out.println("This is GIF file");
            }

        }

        System.out.println(gif1.getVersion());
        System.out.println(Monitor.getmaxHeight());

        //System.out.println(jpg1 instanceof File);


        /*SSDDrive drive = new SSDDrive();
        drive.addFile(gif1);
        drive.addFile(jpg1);
        drive.addFile(mp3);
        drive.listFiles();
        File finder = drive.findFile("nazwa1.gif");
        try {
            System.out.println(finder.getName());
        }catch (NullPointerException e){
            System.out.println("File not found");
        }*/









    }


}
