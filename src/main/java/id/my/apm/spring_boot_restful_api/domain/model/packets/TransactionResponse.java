package id.my.apm.spring_boot_restful_api.domain.model.packets;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionResponse {
    
    private Integer totalDeliveryPrice;

    private Integer totalPricePaidInCash;

    private Integer remainingDeliveryMoney;

    private Integer totalShippingCost;

    private Integer totalFeeShippingCost;

    private Integer totalTransactions;
}
