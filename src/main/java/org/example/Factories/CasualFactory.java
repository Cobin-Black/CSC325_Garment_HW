package org.example.Factories;

import org.example.CasualClasses.CasualPants;
import org.example.CasualClasses.CasualShoes;
import org.example.CasualClasses.CasualTops;
import org.example.interfaces.Pants;
import org.example.interfaces.Shoes;
import org.example.interfaces.Tops;

/*
    This factory will help display all the information I put
        for the Casual classes
*/
public class CasualFactory implements GarmentFactory
{
    //This will print out the top information
    @Override
    public Tops createTops()
    {
        return new CasualTops();
    }

    //This will print out the pants information
    @Override
    public Pants createPants()
    {
        return new CasualPants();
    }

    //This will print out the shoe information
    @Override
    public Shoes createShoes()
    {
        return new CasualShoes();
    }
}
