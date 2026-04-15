package com.demointegration.service;

import com.demointegration.model.Part;
import java.util.List;
import java.util.ArrayList;

public class PartService {

    private List<Part> parts = new ArrayList<>();
    
    public void addPart(Part part) {
        if (part.getPrice() >= 0) {
            parts.add(part);            
        }        
    }
 
    public List<Part> getAllParts() {
        return parts;
    }

    
    /* Converts the entire list of parts into a JSON Array string. */

    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < parts.size(); i++) {
            sb.append(parts.get(i).toJson());

            // Add a comma after every item EXCEPT the last one
            if (i < parts.size() - 1) {
                sb.append(",");                
            }
        }

        sb.append("]");
        return sb.toString();

    }

    public List<Part> getPartBySerialNumber(String serialNumber) {
        List<Part> result = new ArrayList<>();
        for (Part part : parts) {
            if (part.getSerialNumber().equals(serialNumber)) {
                result.add(part);
            }
        }
        return result;
    }




    
    
}
