

package resources;

import java.awt.Image;
import main.utils.ImageLoader;

public class GenericResource extends Resource {

    public GenericResource(String name, int quantity) {
        super(name, quantity);
    }

    @Override
    public Resource createCopy() {
        return new GenericResource(getName(), getQuantity());
    }

    @Override
    public Image getImage() {
        // Fournir une image par défaut pour les ressources génériques
        return ImageLoader.getImage("generic_resource"); // Assurez-vous d'avoir cette image
    }
}
