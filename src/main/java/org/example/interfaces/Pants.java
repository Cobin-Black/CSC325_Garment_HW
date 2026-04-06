package org.example.interfaces;

public interface Pants
{
    //enum to get a range of different lengths for the pants
    public enum Length{SMALL, MEDIUM, LARGE}

    //Prints out the type of pants the user is getting
    void type();

    //Prints out the length the user put in
    void length(Length length);

    //Prints out the color of tha pants
    void color();

    //Prints out that the pants are gonna be altered
    void alter();
}
