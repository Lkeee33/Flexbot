package com.amazon.Codigo;

import com.amazon.coral.annotation.Documentation;
import com.amazon.coral.annotation.EnumValues;
import com.amazon.coral.annotation.Required;
import com.amazon.coral.annotation.Shape;
import com.amazon.coral.annotation.Wrapper;
import com.amazon.coral.annotation.WrapperType;
import com.amazon.coral.annotation.XmlName;
import com.amazon.coral.annotation.XmlNamespace;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import com.jayway.jsonpath.internal.function.text.Length;

/* JADX INFO: loaded from: classes22.dex */
@Shape
@XmlNamespace("http://internal.amazon.com/coral/com.amazon.Codigo/")
@XmlName(Length.TOKEN_NAME)
@Documentation("Official Amazon Length type.")
@Wrapper({WrapperType.INPUT, WrapperType.OUTPUT})
public class length implements Comparable<length> {
    private String unit;
    private double value;

    @Override // java.lang.Comparable
    @Deprecated
    public int compareTo(@Deprecated length lengthVar) {
        if (lengthVar == null) {
            return -1;
        }
        if (lengthVar == this) {
            return 0;
        }
        String unit = getUnit();
        String unit2 = lengthVar.getUnit();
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
        if (getValue() < lengthVar.getValue()) {
            return -1;
        }
        return getValue() > lengthVar.getValue() ? 1 : 0;
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof length) && compareTo((length) obj) == 0;
    }

    @EnumValues({"CM", "M", "KM", "FT", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, "MI"})
    @Required
    @Documentation("Unit of length measurement.")
    public String getUnit() {
        return this.unit;
    }

    @Required
    @Documentation("Length amount (value).")
    public double getValue() {
        return this.value;
    }

    @Deprecated
    public int hashCode() {
        return (getUnit() == null ? 0 : getUnit().hashCode()) + 1 + ((int) getValue());
    }

    public void setUnit(String str) {
        this.unit = str;
    }

    public void setValue(double d2) {
        this.value = d2;
    }
}
