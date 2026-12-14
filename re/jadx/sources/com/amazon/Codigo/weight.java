package com.amazon.Codigo;

import com.amazon.coral.annotation.Documentation;
import com.amazon.coral.annotation.EnumValues;
import com.amazon.coral.annotation.Required;
import com.amazon.coral.annotation.Shape;
import com.amazon.coral.annotation.Wrapper;
import com.amazon.coral.annotation.WrapperType;
import com.amazon.coral.annotation.XmlName;
import com.amazon.coral.annotation.XmlNamespace;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;

/* JADX INFO: loaded from: classes22.dex */
@Shape
@XmlNamespace("http://internal.amazon.com/coral/com.amazon.Codigo/")
@XmlName("weight")
@Documentation("Official Amazon Weight type.")
@Wrapper({WrapperType.INPUT, WrapperType.OUTPUT})
public class weight implements Comparable<weight> {
    private String unit;
    private double value;

    @Override // java.lang.Comparable
    @Deprecated
    public int compareTo(@Deprecated weight weightVar) {
        if (weightVar == null) {
            return -1;
        }
        if (weightVar == this) {
            return 0;
        }
        String unit = getUnit();
        String unit2 = weightVar.getUnit();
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
        if (getValue() < weightVar.getValue()) {
            return -1;
        }
        return getValue() > weightVar.getValue() ? 1 : 0;
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof weight) && compareTo((weight) obj) == 0;
    }

    @EnumValues({"grams", "kilograms", "pounds", "ounces", WeightUnit.GRAMS, WeightUnit.KILOGRAMS, WeightUnit.POUNDS, WeightUnit.HUNDRETH_POUNDS, WeightUnit.OUNCES, "hundredths_pounds", "hundredths of pounds"})
    @Required
    @Documentation("Unit of weight measurement.")
    public String getUnit() {
        return this.unit;
    }

    @Required
    @Documentation("Weight amount (value).")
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
