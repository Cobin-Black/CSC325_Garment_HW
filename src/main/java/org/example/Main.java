package org.example;

import org.example.Factories.CasualFactory;
import org.example.Factories.GarmentFactory;
import org.example.Factories.PartyFactory;
import org.example.Factories.ProfessionalFactory;
import org.example.interfaces.Pants;
import org.example.interfaces.Shoes;
import org.example.interfaces.Tops;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        Tops tops;
        Pants pants;
        Shoes shoes;

        GarmentFactory profFactory = new ProfessionalFactory();
        GarmentFactory casualFactory = new CasualFactory();
        GarmentFactory partyFactory = new PartyFactory();

        //#region Professional Section
        System.out.println("Professional Section:" + "\nTop:");
        tops = profFactory.createTops();
        tops.brand();
        tops.size(Tops.Size.MEDIUM);
        tops.color();

        System.out.println("\nPants:");
        pants = profFactory.createPants();
        pants.type();
        pants.length(Pants.Length.SMALL);
        pants.color();
        pants.alter();

        System.out.println("\nShoes:");
        shoes = profFactory.createShoes();
        shoes.brand();
        shoes.type();
        shoes.size(Shoes.Size.LARGE);
        shoes.color();
        //#endregion

        //#region Casual Section
        System.out.println("\nCasual Section:" + "\nTop:");
        tops = casualFactory.createTops();
        tops.brand();
        tops.size(Tops.Size.SMALL);
        tops.color();
        tops.alter();

        System.out.println("\nPants:");
        pants = casualFactory.createPants();
        pants.type();
        pants.length(Pants.Length.LARGE);
        pants.color();

        System.out.println("\nShoes:");
        shoes = casualFactory.createShoes();
        shoes.brand();
        shoes.type();
        shoes.size(Shoes.Size.SMALL);
        shoes.color();
        //#endregion

        //#region Party Section
        System.out.println("\nParty Section:" + "\nTop:");
        tops = partyFactory.createTops();
        tops.brand();
        tops.size(Tops.Size.LARGE);
        tops.color();

        System.out.println("\nPants:");
        pants = partyFactory.createPants();
        pants.type();
        pants.length(Pants.Length.MEDIUM);
        pants.color();
        pants.alter();

        System.out.println("\nShoes:");
        shoes = partyFactory.createShoes();
        shoes.brand();
        shoes.type();
        shoes.size(Shoes.Size.MEDIUM);
        shoes.color();
        //#endregion
    }
}