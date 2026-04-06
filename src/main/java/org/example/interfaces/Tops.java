package org.example.interfaces;

public interface Tops
{
    public enum Size{SMALL, MEDIUM, LARGE}

    void brand();

    void size(Size size);

    void color();

    void wear();

    void alter();
}