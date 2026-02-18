package org.example.file;

public abstract class AbstractFile implements File {
    protected String name;
    protected int size;

    public AbstractFile(int size, String name) {
        this.size = size;
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
    @Override
    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "AbstractFile{" +
                "name='" + name + '\'' +
                ", size=" + size +
                '}';
    }
}
