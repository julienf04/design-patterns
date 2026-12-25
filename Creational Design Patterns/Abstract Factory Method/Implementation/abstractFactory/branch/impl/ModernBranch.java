package abstractFactory.branch.impl;

import abstractFactory.branch.Branch;
import abstractFactory.pants.Pants;
import abstractFactory.pants.impl.ModernPants;
import abstractFactory.sneaker.Sneaker;
import abstractFactory.sneaker.impl.ModernSneaker;
import abstractFactory.tshirt.Tshirt;
import abstractFactory.tshirt.impl.ModernTshirt;

public class ModernBranch implements Branch {
    @Override
    public Tshirt AddNewTshirt() {
        System.out.println("Adding new modern T-shirt");
        return new ModernTshirt();
    }

    @Override
    public Pants AddNewPants() {
        System.out.println("Adding new modern pants");
        return new ModernPants();
    }

    @Override
    public Sneaker AddNewSneaker() {
        System.out.println("Adding new modern sneaker");
        return new ModernSneaker();
    }
}
