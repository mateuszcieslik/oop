package org.example.file.imagefile;
import org.example.file.AbstractFile;
import org.example.file.FileType;

public abstract class AbstarctImageFile extends AbstractFile {
    protected String name;
    protected int size;

    protected AbstarctImageFile(String name, int size) {
        super (size, name);
    }


    @Override
    public FileType getType() {
        return FileType.IMAGE;
    }


}
