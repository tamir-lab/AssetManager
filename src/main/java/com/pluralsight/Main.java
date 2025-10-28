package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Asset> assets= new ArrayList<>();
        assets.add(new House("Multi-family 6 bd 4 br",
                "12 December 2023",
                1850000,
                "123 Main Street",
                1,
                2563,
                4123));
        assets.add(new House("Duplex",
                "22 October 1983",
                389000,
                "321 2nd Ave",
                3,
                1432,
                1678));
        assets.add(new Vehicle("Tractor",
                "19 June 1989",
                46000,
                "John Deere 4455",
                1988,
                134000));
        assets.add(new Vehicle("Race Car",
                "03 September 2001",
                82000,
                "Ferrari 360",
                2001,
                56000));

        for (Asset asset : assets) {
            System.out.println(asset.getDescription()+ asset.getDateAcquired()+asset.getOriginalCost()+asset.getValue());
        }
    }
}
