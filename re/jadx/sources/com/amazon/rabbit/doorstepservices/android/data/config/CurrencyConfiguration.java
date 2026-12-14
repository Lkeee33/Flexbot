package com.amazon.rabbit.doorstepservices.android.data.config;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrencyConfiguration.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u000e\u001a\u00020\u000fH\u0096\u0080\u0004J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\u0010\u0010\u0013\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001J\n\u0010\u0014\u001a\u00020\u0007H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/config/CurrencyConfiguration;", "", "currencyConfigurationBuilder", "Lcom/amazon/rabbit/doorstepservices/android/data/config/CurrencyConfiguration$Builder;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/android/data/config/CurrencyConfiguration$Builder;)V", "cashOnHandMaxFractionalDigits", "", "getCashOnHandMaxFractionalDigits", "()I", "cashOnHandRoundingMode", "Ljava/math/RoundingMode;", "getCashOnHandRoundingMode", "()Ljava/math/RoundingMode;", "toString", "", "equals", "", "other", "canEqual", "hashCode", "Builder", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CurrencyConfiguration {
    private final int cashOnHandMaxFractionalDigits;
    private final RoundingMode cashOnHandRoundingMode;

    /* JADX INFO: compiled from: CurrencyConfiguration.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/config/CurrencyConfiguration$Builder;", "", "<init>", "()V", "mCashOnHandMaxFractionalDigits", "", "getMCashOnHandMaxFractionalDigits$RabbitAndroidDoorStepServices_release", "()I", "setMCashOnHandMaxFractionalDigits$RabbitAndroidDoorStepServices_release", "(I)V", "mCashOnHandRoundingMode", "Ljava/math/RoundingMode;", "getMCashOnHandRoundingMode$RabbitAndroidDoorStepServices_release", "()Ljava/math/RoundingMode;", "setMCashOnHandRoundingMode$RabbitAndroidDoorStepServices_release", "(Ljava/math/RoundingMode;)V", "withCashOnHandRoundingMode", "cashOnHandRoundingMode", "withCashOnHandMaxFractionalDigits", "cashOnHandMaxFractionalDigits", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/doorstepservices/android/data/config/CurrencyConfiguration;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private int mCashOnHandMaxFractionalDigits;
        private RoundingMode mCashOnHandRoundingMode;

        public final CurrencyConfiguration build() {
            return new CurrencyConfiguration(this, null);
        }

        /* JADX INFO: renamed from: getMCashOnHandMaxFractionalDigits$RabbitAndroidDoorStepServices_release, reason: from getter */
        public final int getMCashOnHandMaxFractionalDigits() {
            return this.mCashOnHandMaxFractionalDigits;
        }

        /* JADX INFO: renamed from: getMCashOnHandRoundingMode$RabbitAndroidDoorStepServices_release, reason: from getter */
        public final RoundingMode getMCashOnHandRoundingMode() {
            return this.mCashOnHandRoundingMode;
        }

        public final void setMCashOnHandMaxFractionalDigits$RabbitAndroidDoorStepServices_release(int i2) {
            this.mCashOnHandMaxFractionalDigits = i2;
        }

        public final void setMCashOnHandRoundingMode$RabbitAndroidDoorStepServices_release(RoundingMode roundingMode) {
            this.mCashOnHandRoundingMode = roundingMode;
        }

        public final Builder withCashOnHandMaxFractionalDigits(int cashOnHandMaxFractionalDigits) {
            this.mCashOnHandMaxFractionalDigits = cashOnHandMaxFractionalDigits;
            return this;
        }

        public final Builder withCashOnHandRoundingMode(RoundingMode cashOnHandRoundingMode) {
            this.mCashOnHandRoundingMode = cashOnHandRoundingMode;
            return this;
        }
    }

    private CurrencyConfiguration(Builder builder) {
        this.cashOnHandMaxFractionalDigits = builder.getMCashOnHandMaxFractionalDigits();
        this.cashOnHandRoundingMode = builder.getMCashOnHandRoundingMode();
    }

    public /* synthetic */ CurrencyConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final boolean canEqual(Object other) {
        return other instanceof CurrencyConfiguration;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        boolean z2 = false;
        if (!(other instanceof CurrencyConfiguration)) {
            return false;
        }
        CurrencyConfiguration currencyConfiguration = (CurrencyConfiguration) other;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.Any");
        if (!currencyConfiguration.canEqual(this) || this.cashOnHandMaxFractionalDigits != currencyConfiguration.cashOnHandMaxFractionalDigits) {
            return false;
        }
        RoundingMode roundingMode = this.cashOnHandRoundingMode;
        if (roundingMode != null ? roundingMode != currencyConfiguration.cashOnHandRoundingMode : currencyConfiguration.cashOnHandRoundingMode != null) {
            z2 = true;
        }
        return !z2;
    }

    public final int getCashOnHandMaxFractionalDigits() {
        return this.cashOnHandMaxFractionalDigits;
    }

    public final RoundingMode getCashOnHandRoundingMode() {
        return this.cashOnHandRoundingMode;
    }

    public int hashCode() {
        int i2 = this.cashOnHandMaxFractionalDigits + 59;
        RoundingMode roundingMode = this.cashOnHandRoundingMode;
        return (i2 * 59) + (roundingMode != null ? roundingMode.hashCode() : 43);
    }

    public String toString() {
        return "CurrencyConfiguration(cashOnHandMaxFractionalDigits=" + this.cashOnHandMaxFractionalDigits + ", cashOnHandRoundingMode=" + this.cashOnHandRoundingMode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
