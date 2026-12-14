package com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDeliverReasonSelectionViewState.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonOption;", "", "id", "", "displayText", "type", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonType;", "category", "Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonCategory;", "isLocked", "", "showCameraIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonType;Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonCategory;ZZ)V", "getId", "()Ljava/lang/String;", "getDisplayText", "getType", "()Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonType;", "getCategory", "()Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonCategory;", "()Z", "getShowCameraIcon", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReasonOption {
    private final ReasonCategory category;
    private final String displayText;
    private final String id;
    private final boolean isLocked;
    private final boolean showCameraIcon;
    private final ReasonType type;

    public ReasonOption(String id, String displayText, ReasonType type, ReasonCategory category, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(category, "category");
        this.id = id;
        this.displayText = displayText;
        this.type = type;
        this.category = category;
        this.isLocked = z2;
        this.showCameraIcon = z3;
    }

    public /* synthetic */ ReasonOption(String str, String str2, ReasonType reasonType, ReasonCategory reasonCategory, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, reasonType, reasonCategory, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3);
    }

    public static /* synthetic */ ReasonOption copy$default(ReasonOption reasonOption, String str, String str2, ReasonType reasonType, ReasonCategory reasonCategory, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reasonOption.id;
        }
        if ((i2 & 2) != 0) {
            str2 = reasonOption.displayText;
        }
        if ((i2 & 4) != 0) {
            reasonType = reasonOption.type;
        }
        if ((i2 & 8) != 0) {
            reasonCategory = reasonOption.category;
        }
        if ((i2 & 16) != 0) {
            z2 = reasonOption.isLocked;
        }
        if ((i2 & 32) != 0) {
            z3 = reasonOption.showCameraIcon;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        return reasonOption.copy(str, str2, reasonType, reasonCategory, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReasonType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ReasonCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowCameraIcon() {
        return this.showCameraIcon;
    }

    public final ReasonOption copy(String id, String displayText, ReasonType type, ReasonCategory category, boolean isLocked, boolean showCameraIcon) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(category, "category");
        return new ReasonOption(id, displayText, type, category, isLocked, showCameraIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReasonOption)) {
            return false;
        }
        ReasonOption reasonOption = (ReasonOption) other;
        return Intrinsics.areEqual(this.id, reasonOption.id) && Intrinsics.areEqual(this.displayText, reasonOption.displayText) && this.type == reasonOption.type && this.category == reasonOption.category && this.isLocked == reasonOption.isLocked && this.showCameraIcon == reasonOption.showCameraIcon;
    }

    public final ReasonCategory getCategory() {
        return this.category;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getShowCameraIcon() {
        return this.showCameraIcon;
    }

    public final ReasonType getType() {
        return this.type;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showCameraIcon) + J$$ExternalSyntheticOutline0.m((this.category.hashCode() + ((this.type.hashCode() + c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.displayText)) * 31)) * 31, 31, this.isLocked);
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.displayText;
        ReasonType reasonType = this.type;
        ReasonCategory reasonCategory = this.category;
        boolean z2 = this.isLocked;
        boolean z3 = this.showCameraIcon;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ReasonOption(id=", str, ", displayText=", str2, ", type=");
        sbM.append(reasonType);
        sbM.append(", category=");
        sbM.append(reasonCategory);
        sbM.append(", isLocked=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sbM, z2, ", showCameraIcon=", z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
