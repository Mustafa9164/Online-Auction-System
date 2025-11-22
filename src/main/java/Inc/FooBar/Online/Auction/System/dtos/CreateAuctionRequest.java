package Inc.FooBar.Online.Auction.System.dtos;

import java.math.BigDecimal;

public class CreateAuctionRequest {

    public String auctionId;
    public String sellerName;
    public BigDecimal minBid;
    public BigDecimal maxBid;
    public BigDecimal participationCost;
}
