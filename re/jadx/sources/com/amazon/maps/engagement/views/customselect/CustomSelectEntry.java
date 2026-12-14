package com.amazon.maps.engagement.views.customselect;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomSelect.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/maps/engagement/views/customselect/CustomSelectEntry;", "", "text", "", "iconName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getIconName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomSelectEntry {
    private final String iconName;
    private final String text;

    public CustomSelectEntry(String text, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.iconName = str;
    }

    public /* synthetic */ CustomSelectEntry(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ CustomSelectEntry copy$default(CustomSelectEntry customSelectEntry, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = customSelectEntry.text;
        }
        if ((i2 & 2) != 0) {
            str2 = customSelectEntry.iconName;
        }
        return customSelectEntry.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    public final CustomSelectEntry copy(String text, String iconName) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new CustomSelectEntry(text, iconName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomSelectEntry)) {
            return false;
        }
        CustomSelectEntry customSelectEntry = (CustomSelectEntry) other;
        return Intrinsics.areEqual(this.text, customSelectEntry.text) && Intrinsics.areEqual(this.iconName, customSelectEntry.iconName);
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.iconName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("CustomSelectEntry(text=", this.text, ", iconName=", this.iconName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
