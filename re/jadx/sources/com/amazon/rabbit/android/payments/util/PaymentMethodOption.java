package com.amazon.rabbit.android.payments.util;

import com.amazon.rabbit.android.payments.sdk.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PaymentMethodOption.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\n\"\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;", "", "nameStringId", "", "isOVDVerified", "", "<init>", "(Ljava/lang/String;IIZ)V", "getNameStringId", "()I", "()Z", "setOVDVerified", "(Z)V", "CASH", "CARD", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PaymentMethodOption {
    CASH(R.string.cod_payment_method_cash, false, 2, null),
    CARD(R.string.cod_payment_method_card, false, 2, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private boolean isOVDVerified;
    private final int nameStringId;

    PaymentMethodOption(int i2, boolean z2) {
        this.nameStringId = i2;
        this.isOVDVerified = z2;
    }

    /* synthetic */ PaymentMethodOption(int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? false : z2);
    }

    public static EnumEntries<PaymentMethodOption> getEntries() {
        return $ENTRIES;
    }

    public final int getNameStringId() {
        return this.nameStringId;
    }

    /* JADX INFO: renamed from: isOVDVerified, reason: from getter */
    public final boolean getIsOVDVerified() {
        return this.isOVDVerified;
    }

    public final void setOVDVerified(boolean z2) {
        this.isOVDVerified = z2;
    }
}
