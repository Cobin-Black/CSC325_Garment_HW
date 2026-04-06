package org.example.interfaces;

public interface Shoes
{
    public enum Size{SMALL, MEDIUM, LARGE}

    void brand();

    void type();

    void size(Size size);

    void color();

    void wear();
}
