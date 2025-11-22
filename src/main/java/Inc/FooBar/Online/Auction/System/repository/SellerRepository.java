package Inc.FooBar.Online.Auction.System.repository;

import Inc.FooBar.Online.Auction.System.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    Optional<Seller> findByName(String name);
}