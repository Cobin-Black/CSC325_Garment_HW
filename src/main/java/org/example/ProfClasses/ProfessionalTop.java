package org.example.ProfClasses;

import org.example.interfaces.Tops;

//This represents the professional tops for the garment factory
public class ProfessionalTop implements Tops
{
    private Size currentSize;

    @Override
    public void brand()
    {
        System.out.println("Lafayette");
    }

    @Override
    public void size(Size size)
    {
        this.currentSize = size;
        System.out.println("The size of your professional top is: " + size);
    }

    @Override
    public void color()
    {
        System.out.println("Wearing a nice, clean looking black top.");
    }

    @Override
    public void alter()
    {
        System.out.println("Making the Lafayette top smaller for you.");
    }
}
