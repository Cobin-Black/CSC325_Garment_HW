package org.example.ProfClasses;

import org.example.interfaces.Shoes;

//This represents the professional shoes for the garment factory
public class ProfessionalShoes implements Shoes
{
    private Size currentSize;

    @Override
    public void brand()
    {
        System.out.println("Lafayette");
    }

    @Override
    public void type()
    {
        System.out.println("Loafers");
    }

    @Override
    public void size(Size size)
    {
        this.currentSize = size;
        System.out.println("The size of your professional shoes is: " + size);
    }

    @Override
    public void color()
    {
        System.out.println("Wearing some nice black shoes.");
    }
}
