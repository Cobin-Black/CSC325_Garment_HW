package org.example.interfaces;

public interface Tops
{
    //enum to get a range of different sizes for the tops
    public enum Size{SMALL, MEDIUM, LARGE}

    //Prints out the type of brand the top is
    void brand();

    //Prints out what size the user puts
    void size(Size size);

    //Prints out the color of the top
    void color();

    //Prints out that the top will be altered
    void alter();
}