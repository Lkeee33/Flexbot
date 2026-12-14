package com.amazon.rabbit.android.securedelivery.operatesecuredeliverysteps;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperateSecureDeliveryStepsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/operatesecuredeliverysteps/SecureDeliveryStep;", "", "prefix", "", "title", "highlighted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPrefix", "()Ljava/lang/String;", "getTitle", "getHighlighted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureDeliveryStep {
    private final boolean highlighted;
    private final String prefix;
    private final String title;

    public SecureDeliveryStep(String str, String title, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.prefix = str;
        this.title = title;
        this.highlighted = z2;
    }

    public static /* synthetic */ SecureDeliveryStep copy$default(SecureDeliveryStep secureDeliveryStep, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = secureDeliveryStep.prefix;
        }
        if ((i2 & 2) != 0) {
            str2 = secureDeliveryStep.title;
        }
        if ((i2 & 4) != 0) {
            z2 = secureDeliveryStep.highlighted;
        }
        return secureDeliveryStep.copy(str, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHighlighted() {
        return this.highlighted;
    }

    public final SecureDeliveryStep copy(String prefix, String title, boolean highlighted) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new SecureDeliveryStep(prefix, title, highlighted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureDeliveryStep)) {
            return false;
        }
        SecureDeliveryStep secureDeliveryStep = (SecureDeliveryStep) other;
        return Intrinsics.areEqual(this.prefix, secureDeliveryStep.prefix) && Intrinsics.areEqual(this.title, secureDeliveryStep.title) && this.highlighted == secureDeliveryStep.highlighted;
    }

    public final boolean getHighlighted() {
        return this.highlighted;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.prefix;
        return Boolean.hashCode(this.highlighted) + c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.title);
    }

    public String toString() {
        String str = this.prefix;
        String str2 = this.title;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SecureDeliveryStep(prefix=", str, ", title=", str2, ", highlighted="), this.highlighted, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
