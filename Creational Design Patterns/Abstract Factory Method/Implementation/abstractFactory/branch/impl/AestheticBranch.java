package abstractFactory.branch.impl;

import abstractFactory.branch.Branch;
import abstractFactory.pants.Pants;
import abstractFactory.pants.impl.AestheticPants;
import abstractFactory.sneaker.Sneaker;
import abstractFactory.sneaker.impl.AestheticSneaker;
import abstractFactory.tshirt.Tshirt;
import abstractFactory.tshirt.impl.AestheticTshirt;

public class AestheticBranch implements Branch {
    @Override
    public Tshirt AddNewTshirt() {
        System.out.println("Adding new aesthetic T-shirt");
        return new AestheticTshirt();
    }

    @Override
    public Pants AddNewPants() {
        System.out.println("Adding new aesthetic pants");
        return new AestheticPants();
    }

    @Override
    public Sneaker AddNewSneaker() {
        System.out.println("Adding new aesthetic sneaker");
        return new AestheticSneaker();
    }
}
