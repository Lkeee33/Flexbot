package com.amazon.rabbit.android.driversafety.reporthazard.iconheadercontent;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconHeaderContentContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\rJ!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/reporthazard/iconheadercontent/IconHeaderContentResult;", "", "reasonSelected", "", "userInput", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReasonSelected$RabbitHazardFeedback_Android_release", "()Ljava/lang/String;", "getUserInput$RabbitHazardFeedback_Android_release", "component1", "component1$RabbitHazardFeedback_Android_release", "component2", "component2$RabbitHazardFeedback_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IconHeaderContentResult {
    private final String reasonSelected;
    private final String userInput;

    /* JADX WARN: Multi-variable type inference failed */
    public IconHeaderContentResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public IconHeaderContentResult(String str, String str2) {
        this.reasonSelected = str;
        this.userInput = str2;
    }

    public /* synthetic */ IconHeaderContentResult(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ IconHeaderContentResult copy$default(IconHeaderContentResult iconHeaderContentResult, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = iconHeaderContentResult.reasonSelected;
        }
        if ((i2 & 2) != 0) {
            str2 = iconHeaderContentResult.userInput;
        }
        return iconHeaderContentResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitHazardFeedback_Android_release, reason: from getter */
    public final String getReasonSelected() {
        return this.reasonSelected;
    }

    /* JADX INFO: renamed from: component2$RabbitHazardFeedback_Android_release, reason: from getter */
    public final String getUserInput() {
        return this.userInput;
    }

    public final IconHeaderContentResult copy(String reasonSelected, String userInput) {
        return new IconHeaderContentResult(reasonSelected, userInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconHeaderContentResult)) {
            return false;
        }
        IconHeaderContentResult iconHeaderContentResult = (IconHeaderContentResult) other;
        return Intrinsics.areEqual(this.reasonSelected, iconHeaderContentResult.reasonSelected) && Intrinsics.areEqual(this.userInput, iconHeaderContentResult.userInput);
    }

    public final String getReasonSelected$RabbitHazardFeedback_Android_release() {
        return this.reasonSelected;
    }

    public final String getUserInput$RabbitHazardFeedback_Android_release() {
        return this.userInput;
    }

    public int hashCode() {
        String str = this.reasonSelected;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userInput;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("IconHeaderContentResult(reasonSelected=", this.reasonSelected, ", userInput=", this.userInput, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
