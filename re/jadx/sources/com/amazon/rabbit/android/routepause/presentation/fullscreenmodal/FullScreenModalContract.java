package com.amazon.rabbit.android.routepause.presentation.fullscreenmodal;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.routepause.models.EnforcementType;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullScreenModalContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jg\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0014\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/FullScreenModalContract;", "", "enforcementType", "Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "enforcementStartTime", "", "enforcementEndTime", "topImage", "", "titleText", "bodyText", "buttonText", "shouldUseFooter", "", "endTimeMillis", "<init>", "(Lcom/amazon/rabbit/android/routepause/models/EnforcementType;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getEnforcementType", "()Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "getEnforcementStartTime", "()J", "getEnforcementEndTime", "getTopImage", "()Ljava/lang/String;", "getTitleText", "getBodyText", "getButtonText", "getShouldUseFooter", "()Z", "getEndTimeMillis", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FullScreenModalContract {
    private final String bodyText;
    private final String buttonText;
    private final long endTimeMillis;
    private final long enforcementEndTime;
    private final long enforcementStartTime;
    private final EnforcementType enforcementType;
    private final boolean shouldUseFooter;
    private final String titleText;
    private final String topImage;

    public FullScreenModalContract(EnforcementType enforcementType, long j2, long j3, String str, String titleText, String bodyText, String str2, boolean z2, long j4) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        this.enforcementType = enforcementType;
        this.enforcementStartTime = j2;
        this.enforcementEndTime = j3;
        this.topImage = str;
        this.titleText = titleText;
        this.bodyText = bodyText;
        this.buttonText = str2;
        this.shouldUseFooter = z2;
        this.endTimeMillis = j4;
    }

    public /* synthetic */ FullScreenModalContract(EnforcementType enforcementType, long j2, long j3, String str, String str2, String str3, String str4, boolean z2, long j4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(enforcementType, j2, j3, (i2 & 8) != 0 ? null : str, str2, str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? false : z2, j4);
    }

    public static /* synthetic */ FullScreenModalContract copy$default(FullScreenModalContract fullScreenModalContract, EnforcementType enforcementType, long j2, long j3, String str, String str2, String str3, String str4, boolean z2, long j4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            enforcementType = fullScreenModalContract.enforcementType;
        }
        if ((i2 & 2) != 0) {
            j2 = fullScreenModalContract.enforcementStartTime;
        }
        if ((i2 & 4) != 0) {
            j3 = fullScreenModalContract.enforcementEndTime;
        }
        if ((i2 & 8) != 0) {
            str = fullScreenModalContract.topImage;
        }
        if ((i2 & 16) != 0) {
            str2 = fullScreenModalContract.titleText;
        }
        if ((i2 & 32) != 0) {
            str3 = fullScreenModalContract.bodyText;
        }
        if ((i2 & 64) != 0) {
            str4 = fullScreenModalContract.buttonText;
        }
        if ((i2 & 128) != 0) {
            z2 = fullScreenModalContract.shouldUseFooter;
        }
        if ((i2 & 256) != 0) {
            j4 = fullScreenModalContract.endTimeMillis;
        }
        long j5 = j4;
        boolean z3 = z2;
        String str5 = str3;
        String str6 = str;
        long j6 = j3;
        return fullScreenModalContract.copy(enforcementType, j2, j6, str6, str2, str5, str4, z3, j5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEnforcementStartTime() {
        return this.enforcementStartTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEnforcementEndTime() {
        return this.enforcementEndTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTopImage() {
        return this.topImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShouldUseFooter() {
        return this.shouldUseFooter;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getEndTimeMillis() {
        return this.endTimeMillis;
    }

    public final FullScreenModalContract copy(EnforcementType enforcementType, long enforcementStartTime, long enforcementEndTime, String topImage, String titleText, String bodyText, String buttonText, boolean shouldUseFooter, long endTimeMillis) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        return new FullScreenModalContract(enforcementType, enforcementStartTime, enforcementEndTime, topImage, titleText, bodyText, buttonText, shouldUseFooter, endTimeMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullScreenModalContract)) {
            return false;
        }
        FullScreenModalContract fullScreenModalContract = (FullScreenModalContract) other;
        return this.enforcementType == fullScreenModalContract.enforcementType && this.enforcementStartTime == fullScreenModalContract.enforcementStartTime && this.enforcementEndTime == fullScreenModalContract.enforcementEndTime && Intrinsics.areEqual(this.topImage, fullScreenModalContract.topImage) && Intrinsics.areEqual(this.titleText, fullScreenModalContract.titleText) && Intrinsics.areEqual(this.bodyText, fullScreenModalContract.bodyText) && Intrinsics.areEqual(this.buttonText, fullScreenModalContract.buttonText) && this.shouldUseFooter == fullScreenModalContract.shouldUseFooter && this.endTimeMillis == fullScreenModalContract.endTimeMillis;
    }

    public final String getBodyText() {
        return this.bodyText;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final long getEndTimeMillis() {
        return this.endTimeMillis;
    }

    public final long getEnforcementEndTime() {
        return this.enforcementEndTime;
    }

    public final long getEnforcementStartTime() {
        return this.enforcementStartTime;
    }

    public final EnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    public final boolean getShouldUseFooter() {
        return this.shouldUseFooter;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final String getTopImage() {
        return this.topImage;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(this.enforcementType.hashCode() * 31, 31, this.enforcementStartTime), 31, this.enforcementEndTime);
        String str = this.topImage;
        int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.titleText), 31, this.bodyText);
        String str2 = this.buttonText;
        return Long.hashCode(this.endTimeMillis) + J$$ExternalSyntheticOutline0.m((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.shouldUseFooter);
    }

    public String toString() {
        EnforcementType enforcementType = this.enforcementType;
        long j2 = this.enforcementStartTime;
        long j3 = this.enforcementEndTime;
        String str = this.topImage;
        String str2 = this.titleText;
        String str3 = this.bodyText;
        String str4 = this.buttonText;
        boolean z2 = this.shouldUseFooter;
        long j4 = this.endTimeMillis;
        StringBuilder sb = new StringBuilder("FullScreenModalContract(enforcementType=");
        sb.append(enforcementType);
        sb.append(", enforcementStartTime=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", enforcementEndTime=", ", topImage=", sb);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", titleText=", str2, ", bodyText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", buttonText=", str4, ", shouldUseFooter=");
        sb.append(z2);
        sb.append(", endTimeMillis=");
        sb.append(j4);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
