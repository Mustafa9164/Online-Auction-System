package Inc.FooBar.Online.Auction.System.controller;

import Inc.FooBar.Online.Auction.System.entity.Buyer;
import Inc.FooBar.Online.Auction.System.entity.Seller;
import Inc.FooBar.Online.Auction.System.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/buyer")
    public ResponseEntity<Buyer> addBuyer(@RequestParam Buyer name){
        Buyer buyer = userService.addBuyer(name);
        return ResponseEntity.ok(buyer);
    }

    @PostMapping("/seller")
    public ResponseEntity<Seller> addSeller(@RequestParam Seller name){
        Seller seller = userService.addSeller(name);
        return  ResponseEntity.ok(seller);
    }
}
