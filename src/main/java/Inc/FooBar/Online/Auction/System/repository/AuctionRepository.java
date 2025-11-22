package Inc.FooBar.Online.Auction.System.repository;

import Inc.FooBar.Online.Auction.System.entity.Auction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuctionRepository extends JpaRepository<Auction, String> {
}