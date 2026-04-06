package org.example.Factories;

import org.example.ProfClasses.ProfessionalPants;
import org.example.ProfClasses.ProfessionalShoes;
import org.example.ProfClasses.ProfessionalTop;
import org.example.interfaces.Pants;
import org.example.interfaces.Shoes;
import org.example.interfaces.Tops;

/*
    This factory will help display all the information I put
        for the Professional classes
*/
public class ProfessionalFactory implements GarmentFactory
{
    //This will print out the top information
    @Override
    public Tops createTops()
    {
        return new ProfessionalTop();
    }

    //This will print out the pants information
    @Override
    public Pants createPants()
    {
        return new ProfessionalPants();
    }

    //This will print out the shoe information
    @Override
    public Shoes createShoes()
    {
        return new ProfessionalShoes();
    }
}
