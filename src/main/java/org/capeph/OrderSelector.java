package org.capeph;

import java.util.ArrayList;
import java.util.List;

public class OrderSelector {

    public enum Criteria {
        MIN_VALUE(-1),
        MAX_VALUE(1);

        private int _val;
        private Criteria(int val) {
            _val = val;
        }

        int val()
        {
            return _val;
        }
    }

    public static List<Order> selectBestOrders(List<Order> orders, int target, Criteria crit) {
        // Calculate the maximum possible size we might need to track.
        // We look up to 2 * target to see if a sum above target is closer than one below.
        int maxCapacity = 0;
        for (Order o : orders) {
            maxCapacity += o.getQuantity().getValue();
        }
        maxCapacity = target;

        // dp[w] will store the maximum value achievable with an exact total size of w.
        // Use nullvalue to represent an unreachable size.
        MarketValue[] dp = new MarketValue[maxCapacity + 1];
        for (int i = 0; i <= maxCapacity; i++) {
            dp[i] = new MarketValue();
        }
        dp[0].setValue(0); // Base case: 0 size has 0 value

        // parent[i][w] tracks if order i was included to reach size w (for reconstruction)
        boolean[][] keep = new boolean[orders.size()][maxCapacity + 1];

        // Fill the DP table
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            MarketValue orderValue = new MarketValue();
            orderValue.from(order.getPrice(), order.getQuantity());

            int intQty = (int) order.getQuantity().getValue();
            // Loop backwards to use each order only once
            for (int w = maxCapacity; w >= intQty; w--) {
                if (!dp[w - intQty].isNull()) {
                    MarketValue newValue = new MarketValue(orderValue).plus(dp[w-intQty]);
                    if (dp[w].isNull() || Decimal.compare(newValue, dp[w]) == crit.val()) {
                        dp[w].setValue(newValue);
                        keep[i][w] = true;
                    }
                }
            }
        }

        // Find the best weight closest to the target
        int bestWeight = target;
        while (dp[bestWeight].isNull() && bestWeight > 0)
        {
            bestWeight--;
        }

        // Reconstruct the selected orders
        List<Order> selectedOrders = new ArrayList<>();
        int currWeight = bestWeight;
        for (int i = orders.size() - 1; i >= 0; i--) {
            if (currWeight >= 0 && keep[i][currWeight]) {
                selectedOrders.add(orders.get(i));
                currWeight -= orders.get(i).getQuantity().getValue();
            }
        }

        return selectedOrders;
    }


}
