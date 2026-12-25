package abstractFactory.branch.impl;

import abstractFactory.branch.Branch;
import abstractFactory.pants.Pants;
import abstractFactory.pants.impl.CowboyPants;
import abstractFactory.sneaker.Sneaker;
import abstractFactory.sneaker.impl.CowboySneaker;
import abstractFactory.tshirt.Tshirt;
import abstractFactory.tshirt.impl.CowboyTshirt;

public class CowboyBranch implements Branch {
    @Override
    public Tshirt AddNewTshirt() {
        System.out.println("Adding new cowboy T-shirt");
        return new CowboyTshirt();
    }

    @Override
    public Pants AddNewPants() {
        System.out.println("Adding new cowboy pants");
        return new CowboyPants();
    }

    @Override
    public Sneaker AddNewSneaker() {
        System.out.println("Adding new cowboy sneaker");
        return new CowboySneaker();
    }
}
