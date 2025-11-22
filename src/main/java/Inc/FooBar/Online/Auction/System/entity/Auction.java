package Inc.FooBar.Online.Auction.System.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "auctions")
public class Auction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  String auctionId;
    @ManyToOne(optional = false)
    private Seller seller;
    private BigDecimal minBid;
    private BigDecimal maxBid;
    private BigDecimal participationCost;
    private boolean closed = false;

}
