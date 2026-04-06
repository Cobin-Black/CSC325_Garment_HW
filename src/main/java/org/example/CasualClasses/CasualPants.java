package org.example.CasualClasses;

import org.example.interfaces.Pants;

//This represents the causal pants for the garment factory
public class CasualPants implements Pants
{
    private Length currentLength;

    @Override
    public void type()
    {
        System.out.println("Slim Jeans");
    }

    @Override
    public void length(Length length)
    {
        this.currentLength = length;
        System.out.println("The length of your jeans is: " + length);
    }

    @Override
    public void color()
    {
        System.out.println("You are wearing a nice denim blue color jean.");
    }

    @Override
    public void alter()
    {
        System.out.println("Making the jeans smaller for you.");
    }
}
