package com.amazon.Codigo;

import com.amazon.coral.annotation.Documentation;
import com.amazon.coral.annotation.MaxLength;
import com.amazon.coral.annotation.MinLength;
import com.amazon.coral.annotation.Required;
import com.amazon.coral.annotation.Shape;
import com.amazon.coral.annotation.Wrapper;
import com.amazon.coral.annotation.WrapperType;
import com.amazon.coral.annotation.XmlName;
import com.amazon.coral.annotation.XmlNamespace;

/* JADX INFO: loaded from: classes22.dex */
@Shape
@XmlNamespace("http://internal.amazon.com/coral/com.amazon.Codigo/")
@XmlName("currency")
@Documentation("Official Amazon Currency type.")
@Wrapper({WrapperType.INPUT, WrapperType.OUTPUT})
public class currency implements Comparable<currency> {
    private String unit;
    private double value;

    @Override // java.lang.Comparable
    @Deprecated
    public int compareTo(@Deprecated currency currencyVar) {
        if (currencyVar == null) {
            return -1;
        }
        if (currencyVar == this) {
            return 0;
        }
        if (getValue() < currencyVar.getValue()) {
            return -1;
        }
        if (getValue() > currencyVar.getValue()) {
            return 1;
        }
        String unit = getUnit();
        String unit2 = currencyVar.getUnit();
        if (unit != unit2) {
            if (unit == null) {
                return -1;
            }
            if (unit2 == null) {
                return 1;
            }
            int iCompareTo = unit.compareTo(unit2);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof currency) && compareTo((currency) obj) == 0;
    }

    @MaxLength(3)
    @Required
    @MinLength(0)
    @Documentation("ISO Currency Code (type of currency).")
    public String getUnit() {
        return this.unit;
    }

    @Required
    @Documentation("Currency amount (value).")
    public double getValue() {
        return this.value;
    }

    @Deprecated
    public int hashCode() {
        return ((int) getValue()) + 1 + (getUnit() == null ? 0 : getUnit().hashCode());
    }

    public void setUnit(String str) {
        this.unit = str;
    }

    public void setValue(double d2) {
        this.value = d2;
    }
}
