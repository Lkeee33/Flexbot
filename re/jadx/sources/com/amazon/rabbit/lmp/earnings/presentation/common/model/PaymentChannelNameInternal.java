package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentChannelsInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \f2\u00020\u0001:\u0004\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "EFT", "RTP", "CARD", "Companion", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$CARD;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$EFT;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$RTP;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PaymentChannelNameInternal {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: PaymentChannelsInternal.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$CARD;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CARD extends PaymentChannelNameInternal {
        public static final CARD INSTANCE = new CARD();

        private CARD() {
            super("CARD", null);
        }
    }

    /* JADX INFO: compiled from: PaymentChannelsInternal.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$Companion;", "", "<init>", "()V", "forValue", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "strValue", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PaymentChannelNameInternal forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            EFT eft = EFT.INSTANCE;
            if (Intrinsics.areEqual(strValue, eft.getValue())) {
                return eft;
            }
            RTP rtp = RTP.INSTANCE;
            if (Intrinsics.areEqual(strValue, rtp.getValue())) {
                return rtp;
            }
            CARD card = CARD.INSTANCE;
            if (Intrinsics.areEqual(strValue, card.getValue())) {
                return card;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PaymentChannelsInternal.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$EFT;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EFT extends PaymentChannelNameInternal {
        public static final EFT INSTANCE = new EFT();

        private EFT() {
            super("EFT", null);
        }
    }

    /* JADX INFO: compiled from: PaymentChannelsInternal.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal$RTP;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/PaymentChannelNameInternal;", "<init>", "()V", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RTP extends PaymentChannelNameInternal {
        public static final RTP INSTANCE = new RTP();

        private RTP() {
            super("RTP", null);
        }
    }

    private PaymentChannelNameInternal(String str) {
        this.value = str;
    }

    public /* synthetic */ PaymentChannelNameInternal(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @JvmStatic
    public static final PaymentChannelNameInternal forValue(String str) {
        return INSTANCE.forValue(str);
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}
