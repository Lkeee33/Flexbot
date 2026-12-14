package com.amazon.rabbit.android.payments.mposprovider.keys;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MposKeyProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/keys/MposKeyConfig;", "", "prodAppKey", "", "demoAppKey", "merchantName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProdAppKey", "()Ljava/lang/String;", "getDemoAppKey", "getMerchantName", "isValid", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MposKeyConfig {
    private final String demoAppKey;
    private final String merchantName;
    private final String prodAppKey;

    public MposKeyConfig(String prodAppKey, String demoAppKey, String merchantName) {
        Intrinsics.checkNotNullParameter(prodAppKey, "prodAppKey");
        Intrinsics.checkNotNullParameter(demoAppKey, "demoAppKey");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        this.prodAppKey = prodAppKey;
        this.demoAppKey = demoAppKey;
        this.merchantName = merchantName;
    }

    public static /* synthetic */ MposKeyConfig copy$default(MposKeyConfig mposKeyConfig, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mposKeyConfig.prodAppKey;
        }
        if ((i2 & 2) != 0) {
            str2 = mposKeyConfig.demoAppKey;
        }
        if ((i2 & 4) != 0) {
            str3 = mposKeyConfig.merchantName;
        }
        return mposKeyConfig.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProdAppKey() {
        return this.prodAppKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDemoAppKey() {
        return this.demoAppKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    public final MposKeyConfig copy(String prodAppKey, String demoAppKey, String merchantName) {
        Intrinsics.checkNotNullParameter(prodAppKey, "prodAppKey");
        Intrinsics.checkNotNullParameter(demoAppKey, "demoAppKey");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        return new MposKeyConfig(prodAppKey, demoAppKey, merchantName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MposKeyConfig)) {
            return false;
        }
        MposKeyConfig mposKeyConfig = (MposKeyConfig) other;
        return Intrinsics.areEqual(this.prodAppKey, mposKeyConfig.prodAppKey) && Intrinsics.areEqual(this.demoAppKey, mposKeyConfig.demoAppKey) && Intrinsics.areEqual(this.merchantName, mposKeyConfig.merchantName);
    }

    public final String getDemoAppKey() {
        return this.demoAppKey;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getProdAppKey() {
        return this.prodAppKey;
    }

    public int hashCode() {
        return this.merchantName.hashCode() + c$$ExternalSyntheticOutline0.m(this.prodAppKey.hashCode() * 31, 31, this.demoAppKey);
    }

    public final boolean isValid() {
        return this.prodAppKey.length() > 0 && this.demoAppKey.length() > 0 && this.merchantName.length() > 0;
    }

    public String toString() {
        String str = this.prodAppKey;
        String str2 = this.demoAppKey;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("MposKeyConfig(prodAppKey=", str, ", demoAppKey=", str2, ", merchantName="), this.merchantName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
