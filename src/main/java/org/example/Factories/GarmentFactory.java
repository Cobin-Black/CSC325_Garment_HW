package org.example.Factories;

import org.example.interfaces.Pants;
import org.example.interfaces.Shoes;
import org.example.interfaces.Tops;

/*
    This will help build the different kind of factories
        needed for Professional, Casual, and Party clothing
*/
public interface GarmentFactory
{
    Tops createTops();
    Pants createPants();
    Shoes createShoes();
}
