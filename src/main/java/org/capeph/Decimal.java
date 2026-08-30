package org.capeph;

public class Decimal {

    private boolean _isNull = true;
    private long _val = 0;

    public Decimal()
    {

    }

    public Decimal(Decimal other)
    {
        setValue(other);
    }

    public long getValue()
    {
        return _isNull ? 0 : _val;
    }

    public boolean isNull()
    {
        return _isNull;
    }

    public void setNull()
    {
        _isNull = true;
    }

    public void setValue(long value)
    {
        _isNull = false;
        _val = value;
    }

    public void setValue(Decimal other)
    {
        _val = other.getValue();
        _isNull = other._isNull;
    }

    public <T extends Decimal> T plus(T other) {
        if (_isNull) {
            _val = other.getValue();
            _isNull = other.isNull();
        }
        else if (!other.isNull()) {
            _val += other.getValue();
        }
        return (T) this;
    }

    public static int compare(Decimal first, Decimal second)
    {
        if (first._isNull) {
            if (second._isNull) {
                return 0;
            }
            return 1;
        }
        if (second._isNull) {
            return -1;
        }
        return Long.compare(first._val, second._val);
    }


}
