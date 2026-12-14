package com.amazon.rabbit.android.securedelivery.selectfallbackreason;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFallbackReasonTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/FallbackReason;", "", EzetapConstants.CODE, "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "title", "", "fallbackTitle", "fallbackUnlockContent", "fallbackLockContent", "fallbackContent", "image", "<init>", "(Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "getTitle", "()Ljava/lang/String;", "getFallbackTitle", "getFallbackUnlockContent", "getFallbackLockContent", "getFallbackContent", "getImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FallbackReason {
    private final FallbackReasonCode code;
    private final String fallbackContent;
    private final String fallbackLockContent;
    private final String fallbackTitle;
    private final String fallbackUnlockContent;
    private final String image;
    private final String title;

    public FallbackReason(FallbackReasonCode code, String title, String fallbackTitle, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fallbackTitle, "fallbackTitle");
        this.code = code;
        this.title = title;
        this.fallbackTitle = fallbackTitle;
        this.fallbackUnlockContent = str;
        this.fallbackLockContent = str2;
        this.fallbackContent = str3;
        this.image = str4;
    }

    public static /* synthetic */ FallbackReason copy$default(FallbackReason fallbackReason, FallbackReasonCode fallbackReasonCode, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fallbackReasonCode = fallbackReason.code;
        }
        if ((i2 & 2) != 0) {
            str = fallbackReason.title;
        }
        if ((i2 & 4) != 0) {
            str2 = fallbackReason.fallbackTitle;
        }
        if ((i2 & 8) != 0) {
            str3 = fallbackReason.fallbackUnlockContent;
        }
        if ((i2 & 16) != 0) {
            str4 = fallbackReason.fallbackLockContent;
        }
        if ((i2 & 32) != 0) {
            str5 = fallbackReason.fallbackContent;
        }
        if ((i2 & 64) != 0) {
            str6 = fallbackReason.image;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return fallbackReason.copy(fallbackReasonCode, str, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FallbackReasonCode getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFallbackTitle() {
        return this.fallbackTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFallbackUnlockContent() {
        return this.fallbackUnlockContent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFallbackLockContent() {
        return this.fallbackLockContent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFallbackContent() {
        return this.fallbackContent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final FallbackReason copy(FallbackReasonCode code, String title, String fallbackTitle, String fallbackUnlockContent, String fallbackLockContent, String fallbackContent, String image) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fallbackTitle, "fallbackTitle");
        return new FallbackReason(code, title, fallbackTitle, fallbackUnlockContent, fallbackLockContent, fallbackContent, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackReason)) {
            return false;
        }
        FallbackReason fallbackReason = (FallbackReason) other;
        return this.code == fallbackReason.code && Intrinsics.areEqual(this.title, fallbackReason.title) && Intrinsics.areEqual(this.fallbackTitle, fallbackReason.fallbackTitle) && Intrinsics.areEqual(this.fallbackUnlockContent, fallbackReason.fallbackUnlockContent) && Intrinsics.areEqual(this.fallbackLockContent, fallbackReason.fallbackLockContent) && Intrinsics.areEqual(this.fallbackContent, fallbackReason.fallbackContent) && Intrinsics.areEqual(this.image, fallbackReason.image);
    }

    public final FallbackReasonCode getCode() {
        return this.code;
    }

    public final String getFallbackContent() {
        return this.fallbackContent;
    }

    public final String getFallbackLockContent() {
        return this.fallbackLockContent;
    }

    public final String getFallbackTitle() {
        return this.fallbackTitle;
    }

    public final String getFallbackUnlockContent() {
        return this.fallbackUnlockContent;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.code.hashCode() * 31, 31, this.title), 31, this.fallbackTitle);
        String str = this.fallbackUnlockContent;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fallbackLockContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fallbackContent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        FallbackReasonCode fallbackReasonCode = this.code;
        String str = this.title;
        String str2 = this.fallbackTitle;
        String str3 = this.fallbackUnlockContent;
        String str4 = this.fallbackLockContent;
        String str5 = this.fallbackContent;
        String str6 = this.image;
        StringBuilder sb = new StringBuilder("FallbackReason(code=");
        sb.append(fallbackReasonCode);
        sb.append(", title=");
        sb.append(str);
        sb.append(", fallbackTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", fallbackUnlockContent=", str3, ", fallbackLockContent=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", fallbackContent=", str5, ", image=");
        return G$$ExternalSyntheticOutline0.m(sb, str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
