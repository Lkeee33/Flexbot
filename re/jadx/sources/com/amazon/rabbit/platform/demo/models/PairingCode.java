package com.amazon.rabbit.platform.demo.models;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: PairingCode.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/PairingCode;", "", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;)V", "toString", "component1", "copy", "equals", "", "other", "hashCode", "", "Companion", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PairingCode {
    public static final int MAX_CODE_LENGTH = 6;
    public static final int MIN_CODE_LENGTH = 4;
    private final String code;

    public PairingCode(String code) {
        int length;
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        if (StringsKt__StringsKt.isBlank(code) || 4 > (length = code.length()) || length >= 7) {
            throw new IllegalArgumentException("Invalid code");
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getCode() {
        return this.code;
    }

    public static /* synthetic */ PairingCode copy$default(PairingCode pairingCode, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pairingCode.code;
        }
        return pairingCode.copy(str);
    }

    public final PairingCode copy(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new PairingCode(code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PairingCode) && Intrinsics.areEqual(this.code, ((PairingCode) other).code);
    }

    public int hashCode() {
        return this.code.hashCode();
    }

    public String toString() {
        return this.code;
    }
}
