package com.demointegration;

import com.demointegration.model.Part;
import com.demointegration.service.PartService;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class ManualTestApp {
    private static final Logger logger = Logger.getLogger(ManualTestApp.class.getName());

    public static void main(String[] args) {
        logger.info("🧪 Starting Manual Execution Test...");

        PartService service = new PartService();

        // add some parts to the service
        
        service.addPart(new Part("C100", "Toyota", 50.0, "Car"));
        service.addPart(new Part("B200", "Yamaha", 1200.0, "Boat"));

        // search for a part by serial number

        String searchId = "B200";
        List<Part> result = service.getPartBySerialNumber(searchId);

        // log the results by serial number
                
        if (!result.isEmpty()) {
            Part found = result.get(0);
            logger.info("RESULT: Found manufacturer " + result.get(0).getManufacturer());
            logger.info("JSON RESULT: " + found.toJson());
        } else {
            logger.warning(String.format("RESULT: Part %s was not found!", searchId));
        }

        // log all parts in JSON format

        logger.info("FULL COLLECTION JSON: ");
        logger.info(service.toJson());
        
        
    }
}