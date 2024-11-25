package main.utils;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ImageLoader {
    private static final Map<String, Image> imageCache = new HashMap<>();

    public static Image getImage(String name) {
        if (!imageCache.containsKey(name)) {
            try {
                ImageIcon icon = new ImageIcon("assets/images/" + name + ".png");
                imageCache.put(name, icon.getImage());
                System.out.println("Image chargée : " + name);
            } catch (Exception e) {
                System.err.println("Erreur : Image introuvable pour " + name);
                return null;
            }
        }
        return imageCache.get(name);
    }
    
}
