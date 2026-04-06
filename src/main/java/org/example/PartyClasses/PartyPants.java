package org.example.PartyClasses;

import org.example.interfaces.Pants;

//This represents the party pants for the garment factory
public class PartyPants implements Pants
{
    private Length currentLength;

    @Override
    public void type()
    {
        System.out.println("Skirt");
    }

    @Override
    public void length(Length length)
    {
        this.currentLength = length;
        System.out.println("The size of your party skirt is: " + length);
    }

    @Override
    public void color()
    {
        System.out.println("The color of your party skirt is yellow.");
    }

    @Override
    public void alter()
    {
        System.out.println("Making the skirt smaller for you.");
    }
}
