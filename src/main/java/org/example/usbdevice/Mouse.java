package org.example.usbdevice;

public class Mouse implements USBDevice {
    private String name;

    public Mouse(String name){
        this.name = name;
    }
    @Override
    public boolean connect() {
        System.out.println("Mouse connected!");
        return true;
    }

    @Override
    public boolean disconnect() {
        System.out.println("Mouse disconnected!");
        return false;
    }

    @Override
    public String getName() {
        return name;
    }


}
