package org.example.interfaces;

public interface Pants
{
    public enum Length{SMALL, MEDIUM, LARGE}

    void type();

    void length(Length length);

    void color();

    void wear();

    void alter();
}
