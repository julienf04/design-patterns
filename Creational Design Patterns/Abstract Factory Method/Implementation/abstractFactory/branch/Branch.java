package abstractFactory.branch;

import abstractFactory.pants.Pants;
import abstractFactory.sneaker.Sneaker;
import abstractFactory.tshirt.Tshirt;

public interface Branch {
    Tshirt AddNewTshirt();
    Pants AddNewPants();
    Sneaker AddNewSneaker();
}
