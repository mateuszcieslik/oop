package org.example.file.musicfile;

import org.example.file.AbstractFile;
import org.example.file.FileType;

public abstract class AbstractMusicFile extends AbstractFile implements MusicFile {

    protected String bandName;
    protected String title;

    protected AbstractMusicFile(String name, int size, String bandName, String title) {
        super(size, name);
        this.bandName = bandName;
        this.title = title;

    }

    @Override
    public FileType getType(){
        return FileType.MUSIC;
    }


}
