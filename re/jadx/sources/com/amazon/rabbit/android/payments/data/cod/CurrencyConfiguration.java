package com.amazon.rabbit.android.payments.data.cod;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes9.dex */
public class CurrencyConfiguration {
    public final int cashOnHandMaxFractionalDigits;
    public final RoundingMode cashOnHandRoundingMode;

    public static class Builder {
        private int mCashOnHandMaxFractionalDigits;
        private RoundingMode mCashOnHandRoundingMode;

        public CurrencyConfiguration build() {
            return new CurrencyConfiguration(this, 0);
        }

        public Builder withCashOnHandMaxFractionalDigits(int i2) {
            this.mCashOnHandMaxFractionalDigits = i2;
            return this;
        }

        public Builder withCashOnHandRoundingMode(RoundingMode roundingMode) {
            this.mCashOnHandRoundingMode = roundingMode;
            return this;
        }
    }

    private CurrencyConfiguration(Builder builder) {
        this.cashOnHandMaxFractionalDigits = builder.mCashOnHandMaxFractionalDigits;
        this.cashOnHandRoundingMode = builder.mCashOnHandRoundingMode;
    }

    public /* synthetic */ CurrencyConfiguration(Builder builder, int i2) {
        this(builder);
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CurrencyConfiguration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CurrencyConfiguration)) {
            return false;
        }
        CurrencyConfiguration currencyConfiguration = (CurrencyConfiguration) obj;
        if (!currencyConfiguration.canEqual(this) || this.cashOnHandMaxFractionalDigits != currencyConfiguration.cashOnHandMaxFractionalDigits) {
            return false;
        }
        RoundingMode roundingMode = this.cashOnHandRoundingMode;
        RoundingMode roundingMode2 = currencyConfiguration.cashOnHandRoundingMode;
        return roundingMode != null ? roundingMode.equals(roundingMode2) : roundingMode2 == null;
    }

    public int hashCode() {
        int i2 = this.cashOnHandMaxFractionalDigits + 59;
        RoundingMode roundingMode = this.cashOnHandRoundingMode;
        return (i2 * 59) + (roundingMode == null ? 43 : roundingMode.hashCode());
    }

    public String toString() {
        return "CurrencyConfiguration(cashOnHandMaxFractionalDigits=" + this.cashOnHandMaxFractionalDigits + ", cashOnHandRoundingMode=" + this.cashOnHandRoundingMode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
