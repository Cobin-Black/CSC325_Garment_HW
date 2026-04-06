package org.example.ProfClasses;

import org.example.interfaces.Pants;

//This represents the professional pants for the garment factory
public class ProfessionalPants implements Pants
{
    private Length currentLength;

    @Override
    public void type()
    {
        System.out.println("Slim");
    }

    @Override
    public void length(Length length)
    {
        this.currentLength = length;
        System.out.println("The size of your professional pants is: " + length);
    }

    @Override
    public void color()
    {
        System.out.println("Wearing a nice, clean looking black pants.");
    }

    @Override
    public void alter()
    {
        System.out.println("Making the pants smaller for you.");
    }
}
