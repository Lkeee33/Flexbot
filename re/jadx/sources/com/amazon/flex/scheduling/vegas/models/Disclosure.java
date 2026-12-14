package com.amazon.flex.scheduling.vegas.models;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/Disclosure;", "", "headerText", "", "descriptionText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getDescriptionText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Disclosure {
    public static final int $stable = 0;
    private final String descriptionText;
    private final String headerText;

    public Disclosure(String str, String descriptionText) {
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        this.headerText = str;
        this.descriptionText = descriptionText;
    }

    public static /* synthetic */ Disclosure copy$default(Disclosure disclosure, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = disclosure.headerText;
        }
        if ((i2 & 2) != 0) {
            str2 = disclosure.descriptionText;
        }
        return disclosure.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final Disclosure copy(String headerText, String descriptionText) {
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        return new Disclosure(headerText, descriptionText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Disclosure)) {
            return false;
        }
        Disclosure disclosure = (Disclosure) other;
        return Intrinsics.areEqual(this.headerText, disclosure.headerText) && Intrinsics.areEqual(this.descriptionText, disclosure.descriptionText);
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public int hashCode() {
        String str = this.headerText;
        return this.descriptionText.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("Disclosure(headerText=", this.headerText, ", descriptionText=", this.descriptionText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
