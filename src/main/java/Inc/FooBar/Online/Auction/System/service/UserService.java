package Inc.FooBar.Online.Auction.System.service;

import Inc.FooBar.Online.Auction.System.entity.Buyer;
import Inc.FooBar.Online.Auction.System.entity.Seller;
import Inc.FooBar.Online.Auction.System.repository.BuyerRepository;
import Inc.FooBar.Online.Auction.System.repository.SellerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private BuyerRepository buyerRepository;
    private SellerRepository sellerRepository;

    UserService(BuyerRepository buyerRepository,SellerRepository sellerRepository){
        this.buyerRepository=buyerRepository;
        this.sellerRepository=sellerRepository;
    }

    @Transactional
    public Buyer addBuyer(Buyer name) {
        Buyer buyer = buyerRepository.save(name);
        return  buyer;
    }

    public Seller addSeller(Seller name){
        Seller seller = sellerRepository.save(name);
        return  seller;
    }

    public Buyer findBuyerByName(String name){
        Buyer byName = buyerRepository.findByName(name).orElse(null);
        return  byName;
    }

    public Seller findSellerByName(String name){
        Seller seller = sellerRepository.findByName(name).orElse(null);
        return seller;
    }
}
