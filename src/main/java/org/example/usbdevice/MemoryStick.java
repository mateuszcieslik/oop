package org.example.usbdevice;

public class MemoryStick implements USBDevice {
    private String name;
    private boolean eject = false;

    public MemoryStick (String name){
        this.name = name;
    }
    @Override
    public boolean connect() {
        System.out.println("Memory Stick connected!");
        return true;
    }

    @Override
    public boolean disconnect() {
        if(!eject){
            System.out.println("Please eject device!");
            return false;
        }else {
            System.out.println("Memory stick disconnected!");
            return true;
        }
    }

    @Override
    public String getName() {
        return name;
    }

    public void eject(){
        System.out.println("Ejecting memory stick");
        eject = true;
    }





}
