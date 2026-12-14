package com.amazon.rabbit.lmp.earnings.utils;

import com.amazon.rabbit.android.shared.data.currency.RabbitCurrencyFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CurrencyFormat.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat;", "", "format", "Lcom/amazon/rabbit/android/shared/data/currency/RabbitCurrencyFormat;", "<init>", "(Lcom/amazon/rabbit/android/shared/data/currency/RabbitCurrencyFormat;)V", "getFormat", "()Lcom/amazon/rabbit/android/shared/data/currency/RabbitCurrencyFormat;", "HideFractionalZeroes", "WithFractionalZeroes", "Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat$HideFractionalZeroes;", "Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat$WithFractionalZeroes;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CurrencyFormat {
    private final RabbitCurrencyFormat format;

    /* JADX INFO: compiled from: CurrencyFormat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat$HideFractionalZeroes;", "Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideFractionalZeroes extends CurrencyFormat {
        public static final HideFractionalZeroes INSTANCE = new HideFractionalZeroes();

        private HideFractionalZeroes() {
            RabbitCurrencyFormat rabbitCurrencyFormat = new RabbitCurrencyFormat();
            rabbitCurrencyFormat.setHideFractionalZeroes(true);
            super(rabbitCurrencyFormat, null);
        }
    }

    /* JADX INFO: compiled from: CurrencyFormat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat$WithFractionalZeroes;", "Lcom/amazon/rabbit/lmp/earnings/utils/CurrencyFormat;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WithFractionalZeroes extends CurrencyFormat {
        public static final WithFractionalZeroes INSTANCE = new WithFractionalZeroes();

        private WithFractionalZeroes() {
            super(new RabbitCurrencyFormat(), null);
        }
    }

    private CurrencyFormat(RabbitCurrencyFormat rabbitCurrencyFormat) {
        this.format = rabbitCurrencyFormat;
    }

    public /* synthetic */ CurrencyFormat(RabbitCurrencyFormat rabbitCurrencyFormat, DefaultConstructorMarker defaultConstructorMarker) {
        this(rabbitCurrencyFormat);
    }

    public final RabbitCurrencyFormat getFormat() {
        return this.format;
    }
}
