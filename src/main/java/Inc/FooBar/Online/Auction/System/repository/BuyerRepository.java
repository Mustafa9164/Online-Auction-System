package Inc.FooBar.Online.Auction.System.repository;

import Inc.FooBar.Online.Auction.System.entity.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BuyerRepository extends JpaRepository<Buyer, Long> {

    Optional<Buyer> findByName(String name);
}