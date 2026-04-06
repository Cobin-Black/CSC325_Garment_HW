package org.example.CasualClasses;

import org.example.interfaces.Shoes;

//This represents the causal shoes for the garment factory
public class CasualShoes implements Shoes
{
    private Size currentSize;

    @Override
    public void brand()
    {
        System.out.println("Adidas");
    }

    @Override
    public void type()
    {
        System.out.println("Sneakers");
    }

    @Override
    public void size(Size size)
    {
        this.currentSize = size;
        System.out.println("The size sneaker you are wearing is: " + size);
    }

    @Override
    public void color()
    {
        System.out.println("You are wearing a nice brown Adidas sneaker.");
    }
}
