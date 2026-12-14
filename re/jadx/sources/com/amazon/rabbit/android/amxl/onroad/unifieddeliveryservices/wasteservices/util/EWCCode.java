package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteEWCCodeOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000b\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "", EzetapConstants.CODE, "", "isHazardous", "", "<init>", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "()Z", "toString", "component1", "component2", "copy", "equals", "other", "hashCode", "", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EWCCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EWCCode noneCode = new EWCCode("None of above", false);
    private final String code;
    private final boolean isHazardous;

    /* JADX INFO: compiled from: WasteEWCCodeOptions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode$Companion;", "", "<init>", "()V", "noneCode", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "getNoneCode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EWCCode getNoneCode() {
            return EWCCode.noneCode;
        }
    }

    public EWCCode(String code, boolean z2) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.isHazardous = z2;
    }

    public static /* synthetic */ EWCCode copy$default(EWCCode eWCCode, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = eWCCode.code;
        }
        if ((i2 & 2) != 0) {
            z2 = eWCCode.isHazardous;
        }
        return eWCCode.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsHazardous() {
        return this.isHazardous;
    }

    public final EWCCode copy(String code, boolean isHazardous) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new EWCCode(code, isHazardous);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EWCCode)) {
            return false;
        }
        EWCCode eWCCode = (EWCCode) other;
        return Intrinsics.areEqual(this.code, eWCCode.code) && this.isHazardous == eWCCode.isHazardous;
    }

    public final String getCode() {
        return this.code;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isHazardous) + (this.code.hashCode() * 31);
    }

    public final boolean isHazardous() {
        return this.isHazardous;
    }

    public String toString() {
        return this.code;
    }
}
