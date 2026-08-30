package org.capeph;

public class MarketValue extends Decimal {

    public MarketValue(MarketValue orderValue) {
        super(orderValue);
    }

    public MarketValue() {
        super();
    }

    public void from(Price px, Quantity qty)
    {
        if(px.isNull() | qty.isNull()) {
            setNull();
        }
        setValue(px.getValue()*qty.getValue());
    }
}
