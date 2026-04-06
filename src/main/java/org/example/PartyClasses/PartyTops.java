package org.example.PartyClasses;

import org.example.interfaces.Tops;

//This represents the party tops for the garment factory
public class PartyTops implements Tops
{
    private Size currentSize;

    @Override
    public void brand()
    {
        System.out.println("Zara");
    }

    @Override
    public void size(Size size)
    {
        this.currentSize = size;
        System.out.println("The size of your party top is: " + size);
    }

    @Override
    public void color()
    {
        System.out.println("You are wearing a purple party dress.");
    }

    @Override
    public void alter()
    {
        System.out.println("Making the top smaller for you.");
    }
}
