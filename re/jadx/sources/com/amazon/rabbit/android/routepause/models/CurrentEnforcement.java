package com.amazon.rabbit.android.routepause.models;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrentEnforcement.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0014\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u001f\"\u0004\b%\u0010!R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010,¨\u0006>"}, d2 = {"Lcom/amazon/rabbit/android/routepause/models/CurrentEnforcement;", "", "enforcementId", "", "enforcementName", "enforcementType", "Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "enforcementStartTime", "", "enforcementEndTime", "enforcementOriginalEndTime", "hasDismissibleToast", "", "hasEnforcedDuration", "isToastActive", "isBlockingModalActive", ExtendedNewsfeedRow.PRIORITY, "", "metadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/routepause/models/EnforcementType;JJJZZZZILjava/lang/String;)V", "getEnforcementId", "()Ljava/lang/String;", "getEnforcementName", "getEnforcementType", "()Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "getEnforcementStartTime", "()J", "getEnforcementEndTime", "getEnforcementOriginalEndTime", "getHasDismissibleToast", "()Z", "setHasDismissibleToast", "(Z)V", "getHasEnforcedDuration", "setHasEnforcedDuration", "setToastActive", "setBlockingModalActive", "getPriority", "()I", "setPriority", "(I)V", "getMetadata", "setMetadata", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CurrentEnforcement {
    private final long enforcementEndTime;
    private final String enforcementId;
    private final String enforcementName;
    private final long enforcementOriginalEndTime;
    private final long enforcementStartTime;
    private final EnforcementType enforcementType;
    private boolean hasDismissibleToast;
    private boolean hasEnforcedDuration;
    private boolean isBlockingModalActive;
    private boolean isToastActive;
    private String metadata;
    private int priority;

    public CurrentEnforcement(String enforcementId, String enforcementName, EnforcementType enforcementType, long j2, long j3, long j4, boolean z2, boolean z3, boolean z4, boolean z5, int i2, String metadata) {
        Intrinsics.checkNotNullParameter(enforcementId, "enforcementId");
        Intrinsics.checkNotNullParameter(enforcementName, "enforcementName");
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.enforcementId = enforcementId;
        this.enforcementName = enforcementName;
        this.enforcementType = enforcementType;
        this.enforcementStartTime = j2;
        this.enforcementEndTime = j3;
        this.enforcementOriginalEndTime = j4;
        this.hasDismissibleToast = z2;
        this.hasEnforcedDuration = z3;
        this.isToastActive = z4;
        this.isBlockingModalActive = z5;
        this.priority = i2;
        this.metadata = metadata;
    }

    public /* synthetic */ CurrentEnforcement(String str, String str2, EnforcementType enforcementType, long j2, long j3, long j4, boolean z2, boolean z3, boolean z4, boolean z5, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, enforcementType, j2, j3, j4, (i3 & 64) != 0 ? true : z2, (i3 & 128) != 0 ? false : z3, z4, z5, i2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnforcementId() {
        return this.enforcementId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsBlockingModalActive() {
        return this.isBlockingModalActive;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEnforcementName() {
        return this.enforcementName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEnforcementStartTime() {
        return this.enforcementStartTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEnforcementEndTime() {
        return this.enforcementEndTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getEnforcementOriginalEndTime() {
        return this.enforcementOriginalEndTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasDismissibleToast() {
        return this.hasDismissibleToast;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasEnforcedDuration() {
        return this.hasEnforcedDuration;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsToastActive() {
        return this.isToastActive;
    }

    public final CurrentEnforcement copy(String enforcementId, String enforcementName, EnforcementType enforcementType, long enforcementStartTime, long enforcementEndTime, long enforcementOriginalEndTime, boolean hasDismissibleToast, boolean hasEnforcedDuration, boolean isToastActive, boolean isBlockingModalActive, int priority, String metadata) {
        Intrinsics.checkNotNullParameter(enforcementId, "enforcementId");
        Intrinsics.checkNotNullParameter(enforcementName, "enforcementName");
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new CurrentEnforcement(enforcementId, enforcementName, enforcementType, enforcementStartTime, enforcementEndTime, enforcementOriginalEndTime, hasDismissibleToast, hasEnforcedDuration, isToastActive, isBlockingModalActive, priority, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentEnforcement)) {
            return false;
        }
        CurrentEnforcement currentEnforcement = (CurrentEnforcement) other;
        return Intrinsics.areEqual(this.enforcementId, currentEnforcement.enforcementId) && Intrinsics.areEqual(this.enforcementName, currentEnforcement.enforcementName) && this.enforcementType == currentEnforcement.enforcementType && this.enforcementStartTime == currentEnforcement.enforcementStartTime && this.enforcementEndTime == currentEnforcement.enforcementEndTime && this.enforcementOriginalEndTime == currentEnforcement.enforcementOriginalEndTime && this.hasDismissibleToast == currentEnforcement.hasDismissibleToast && this.hasEnforcedDuration == currentEnforcement.hasEnforcedDuration && this.isToastActive == currentEnforcement.isToastActive && this.isBlockingModalActive == currentEnforcement.isBlockingModalActive && this.priority == currentEnforcement.priority && Intrinsics.areEqual(this.metadata, currentEnforcement.metadata);
    }

    public final long getEnforcementEndTime() {
        return this.enforcementEndTime;
    }

    public final String getEnforcementId() {
        return this.enforcementId;
    }

    public final String getEnforcementName() {
        return this.enforcementName;
    }

    public final long getEnforcementOriginalEndTime() {
        return this.enforcementOriginalEndTime;
    }

    public final long getEnforcementStartTime() {
        return this.enforcementStartTime;
    }

    public final EnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    public final boolean getHasDismissibleToast() {
        return this.hasDismissibleToast;
    }

    public final boolean getHasEnforcedDuration() {
        return this.hasEnforcedDuration;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final int getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return this.metadata.hashCode() + F$$ExternalSyntheticOutline0.m(this.priority, J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m((this.enforcementType.hashCode() + c$$ExternalSyntheticOutline0.m(this.enforcementId.hashCode() * 31, 31, this.enforcementName)) * 31, 31, this.enforcementStartTime), 31, this.enforcementEndTime), 31, this.enforcementOriginalEndTime), 31, this.hasDismissibleToast), 31, this.hasEnforcedDuration), 31, this.isToastActive), 31, this.isBlockingModalActive), 31);
    }

    public final boolean isBlockingModalActive() {
        return this.isBlockingModalActive;
    }

    public final boolean isToastActive() {
        return this.isToastActive;
    }

    public final void setBlockingModalActive(boolean z2) {
        this.isBlockingModalActive = z2;
    }

    public final void setHasDismissibleToast(boolean z2) {
        this.hasDismissibleToast = z2;
    }

    public final void setHasEnforcedDuration(boolean z2) {
        this.hasEnforcedDuration = z2;
    }

    public final void setMetadata(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.metadata = str;
    }

    public final void setPriority(int i2) {
        this.priority = i2;
    }

    public final void setToastActive(boolean z2) {
        this.isToastActive = z2;
    }

    public String toString() {
        String str = this.enforcementId;
        String str2 = this.enforcementName;
        EnforcementType enforcementType = this.enforcementType;
        long j2 = this.enforcementStartTime;
        long j3 = this.enforcementEndTime;
        long j4 = this.enforcementOriginalEndTime;
        boolean z2 = this.hasDismissibleToast;
        boolean z3 = this.hasEnforcedDuration;
        boolean z4 = this.isToastActive;
        boolean z5 = this.isBlockingModalActive;
        int i2 = this.priority;
        String str3 = this.metadata;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CurrentEnforcement(enforcementId=", str, ", enforcementName=", str2, ", enforcementType=");
        sbM.append(enforcementType);
        sbM.append(", enforcementStartTime=");
        sbM.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", enforcementEndTime=", ", enforcementOriginalEndTime=", sbM);
        sbM.append(j4);
        sbM.append(", hasDismissibleToast=");
        sbM.append(z2);
        sbM.append(", hasEnforcedDuration=");
        sbM.append(z3);
        sbM.append(", isToastActive=");
        sbM.append(z4);
        sbM.append(", isBlockingModalActive=");
        sbM.append(z5);
        sbM.append(", priority=");
        sbM.append(i2);
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, ", metadata=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
