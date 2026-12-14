package com.amazon.rabbit.lmp.earnings.gateway.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/Mileage;", "", "amount", "Ljava/math/BigDecimal;", "unit", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/MileageUnit;", "<init>", "(Ljava/math/BigDecimal;Lcom/amazon/rabbit/lmp/earnings/gateway/models/MileageUnit;)V", "getAmount", "()Ljava/math/BigDecimal;", "getUnit", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/MileageUnit;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Mileage {
    private final BigDecimal amount;
    private final MileageUnit unit;

    public Mileage(BigDecimal amount, MileageUnit unit) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.amount = amount;
        this.unit = unit;
    }

    public static /* synthetic */ Mileage copy$default(Mileage mileage, BigDecimal bigDecimal, MileageUnit mileageUnit, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bigDecimal = mileage.amount;
        }
        if ((i2 & 2) != 0) {
            mileageUnit = mileage.unit;
        }
        return mileage.copy(bigDecimal, mileageUnit);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MileageUnit getUnit() {
        return this.unit;
    }

    public final Mileage copy(BigDecimal amount, MileageUnit unit) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new Mileage(amount, unit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mileage)) {
            return false;
        }
        Mileage mileage = (Mileage) other;
        return Intrinsics.areEqual(this.amount, mileage.amount) && this.unit == mileage.unit;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final MileageUnit getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return this.unit.hashCode() + (this.amount.hashCode() * 31);
    }

    public String toString() {
        return "Mileage(amount=" + this.amount + ", unit=" + this.unit + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
