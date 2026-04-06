package org.example.Factories;

import org.example.PartyClasses.PartyPants;
import org.example.PartyClasses.PartyShoes;
import org.example.PartyClasses.PartyTops;
import org.example.interfaces.Pants;
import org.example.interfaces.Shoes;
import org.example.interfaces.Tops;

/*
    This factory will help display all the information I put
        for the Party classes
*/
public class PartyFactory implements GarmentFactory
{
    //This will print out the top information
    @Override
    public Tops createTops()
    {
        return new PartyTops();
    }

    //This will print out the pants information
    @Override
    public Pants createPants()
    {
        return new PartyPants();
    }

    //This will print out the shoe information
    @Override
    public Shoes createShoes()
    {
        return new PartyShoes();
    }
}
