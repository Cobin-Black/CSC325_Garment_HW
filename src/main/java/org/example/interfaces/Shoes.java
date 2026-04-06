package org.example.interfaces;

public interface Shoes
{
    //enum to get a range of different sizes for the shoes
    public enum Size{SMALL, MEDIUM, LARGE}

    //Prints out the type of brand the shoe is
    void brand();

    //Prints out what type of shoe it is
    void type();

    //Prints out the size the shoe is from the user
    void size(Size size);

    //Prints out the color of the shoe
    void color();
}
