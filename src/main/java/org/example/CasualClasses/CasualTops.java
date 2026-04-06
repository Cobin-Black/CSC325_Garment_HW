package org.example.CasualClasses;

import org.example.interfaces.Tops;

//This represents the causal tops for the garment factory
public class CasualTops implements Tops
{
    private Size currentSize;

    @Override
    public void brand()
    {
        System.out.println("Levi");
    }

    @Override
    public void size(Size size)
    {
        this.currentSize = size;
        System.out.println("The size for your casual top is: " + size);
    }

    @Override
    public void color()
    {
        System.out.println("You are wearing a nice blue Levi shirt.");
    }

    @Override
    public void alter()
    {
        System.out.println("Making the top smaller for you.");
    }
}
