package org.carParking.Controller;

import org.carParking.Services.CarEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class CarEntryController {
    @Autowired
    private CarEntryService carEntryService;
//    scan QR code and redirect /token
    @GetMapping("/scan")
    private ResponseEntity<?> ScanAndRedirect(@RequestParam("qrData") String data){
        URI uri= URI.create("/token?data="+ URLEncoder.encode(data, StandardCharsets.UTF_8));
        return ResponseEntity.status(HttpStatus.FOUND).location(uri).build();
    }
//    create token
//    make payment and give invoice with QR code

}
