package Inc.FooBar.Online.Auction.System.repository;

import Inc.FooBar.Online.Auction.System.entity.Auction;
import Inc.FooBar.Online.Auction.System.entity.Bid;
import Inc.FooBar.Online.Auction.System.entity.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BidRepository extends JpaRepository<Bid, Long> {

    List<Bid> findByAuction(Auction auction);
    Optional<Bid> findByAuctionAndBuyer(Auction auction, Buyer buyer);
}