package org.example.PartyClasses;

import org.example.interfaces.Shoes;

//This represents the party shoes for the garment factory
public class PartyShoes implements Shoes
{
    private Size currentSize;

    @Override
    public void brand()
    {
        System.out.println("Jimmy Choo");
    }

    @Override
    public void type()
    {
        System.out.println("High Heel");
    }

    @Override
    public void size(Size size)
    {
        this.currentSize = size;
        System.out.println("The size of your high heel is: " + size);
    }

    @Override
    public void color()
    {
        System.out.println("You are wearing nice black high heals.");
    }
}
