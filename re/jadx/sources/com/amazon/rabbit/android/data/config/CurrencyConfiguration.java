package com.amazon.rabbit.android.data.config;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrencyConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/data/config/CurrencyConfiguration;", "", "cashOnHandMaxFractionalDigits", "", "cashOnHandRoundingMode", "Ljava/math/RoundingMode;", "<init>", "(ILjava/math/RoundingMode;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Builder", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CurrencyConfiguration {
    public static final int $stable = 0;
    public final int cashOnHandMaxFractionalDigits;
    public final RoundingMode cashOnHandRoundingMode;

    /* JADX INFO: compiled from: CurrencyConfiguration.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/config/CurrencyConfiguration$Builder;", "", "<init>", "()V", "mCashOnHandMaxFractionalDigits", "", "mCashOnHandRoundingMode", "Ljava/math/RoundingMode;", "withCashOnHandRoundingMode", "cashOnHandRoundingMode", "withCashOnHandMaxFractionalDigits", "cashOnHandMaxFractionalDigits", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/data/config/CurrencyConfiguration;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private int mCashOnHandMaxFractionalDigits;
        private RoundingMode mCashOnHandRoundingMode = RoundingMode.UNNECESSARY;

        public final CurrencyConfiguration build() {
            return new CurrencyConfiguration(this.mCashOnHandMaxFractionalDigits, this.mCashOnHandRoundingMode, null);
        }

        public final Builder withCashOnHandMaxFractionalDigits(int cashOnHandMaxFractionalDigits) {
            this.mCashOnHandMaxFractionalDigits = cashOnHandMaxFractionalDigits;
            return this;
        }

        public final Builder withCashOnHandRoundingMode(RoundingMode cashOnHandRoundingMode) {
            Intrinsics.checkNotNullParameter(cashOnHandRoundingMode, "cashOnHandRoundingMode");
            this.mCashOnHandRoundingMode = cashOnHandRoundingMode;
            return this;
        }
    }

    private CurrencyConfiguration(int i2, RoundingMode roundingMode) {
        this.cashOnHandMaxFractionalDigits = i2;
        this.cashOnHandRoundingMode = roundingMode;
    }

    public /* synthetic */ CurrencyConfiguration(int i2, RoundingMode roundingMode, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, roundingMode);
    }

    public static /* synthetic */ CurrencyConfiguration copy$default(CurrencyConfiguration currencyConfiguration, int i2, RoundingMode roundingMode, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = currencyConfiguration.cashOnHandMaxFractionalDigits;
        }
        if ((i3 & 2) != 0) {
            roundingMode = currencyConfiguration.cashOnHandRoundingMode;
        }
        return currencyConfiguration.copy(i2, roundingMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCashOnHandMaxFractionalDigits() {
        return this.cashOnHandMaxFractionalDigits;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoundingMode getCashOnHandRoundingMode() {
        return this.cashOnHandRoundingMode;
    }

    public final CurrencyConfiguration copy(int cashOnHandMaxFractionalDigits, RoundingMode cashOnHandRoundingMode) {
        Intrinsics.checkNotNullParameter(cashOnHandRoundingMode, "cashOnHandRoundingMode");
        return new CurrencyConfiguration(cashOnHandMaxFractionalDigits, cashOnHandRoundingMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyConfiguration)) {
            return false;
        }
        CurrencyConfiguration currencyConfiguration = (CurrencyConfiguration) other;
        return this.cashOnHandMaxFractionalDigits == currencyConfiguration.cashOnHandMaxFractionalDigits && this.cashOnHandRoundingMode == currencyConfiguration.cashOnHandRoundingMode;
    }

    public int hashCode() {
        return this.cashOnHandRoundingMode.hashCode() + (Integer.hashCode(this.cashOnHandMaxFractionalDigits) * 31);
    }

    public String toString() {
        return "CurrencyConfiguration(cashOnHandMaxFractionalDigits=" + this.cashOnHandMaxFractionalDigits + ", cashOnHandRoundingMode=" + this.cashOnHandRoundingMode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
