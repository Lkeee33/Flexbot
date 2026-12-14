package com.amazon.meridian.compose.list;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.meridian.compose.icon.MeridianIconDetails;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/meridian/compose/list/ListItem;", "", "label", "", "subtext", "value", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/compose/icon/MeridianIconDetails;", "showChevron", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/meridian/compose/icon/MeridianIconDetails;Z)V", "getLabel", "()Ljava/lang/String;", "getSubtext", "getValue", "getIcon", "()Lcom/amazon/meridian/compose/icon/MeridianIconDetails;", "getShowChevron", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class ListItem {
    private final MeridianIconDetails icon;
    private final String label;
    private final boolean showChevron;
    private final String subtext;
    private final String value;

    public ListItem(String label, String str, String str2, MeridianIconDetails meridianIconDetails, boolean z2) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.subtext = str;
        this.value = str2;
        this.icon = meridianIconDetails;
        this.showChevron = z2;
    }

    public /* synthetic */ ListItem(String str, String str2, String str3, MeridianIconDetails meridianIconDetails, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : meridianIconDetails, (i2 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ ListItem copy$default(ListItem listItem, String str, String str2, String str3, MeridianIconDetails meridianIconDetails, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = listItem.label;
        }
        if ((i2 & 2) != 0) {
            str2 = listItem.subtext;
        }
        if ((i2 & 4) != 0) {
            str3 = listItem.value;
        }
        if ((i2 & 8) != 0) {
            meridianIconDetails = listItem.icon;
        }
        if ((i2 & 16) != 0) {
            z2 = listItem.showChevron;
        }
        boolean z3 = z2;
        String str4 = str3;
        return listItem.copy(str, str2, str4, meridianIconDetails, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MeridianIconDetails getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowChevron() {
        return this.showChevron;
    }

    public final ListItem copy(String label, String subtext, String value, MeridianIconDetails icon, boolean showChevron) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new ListItem(label, subtext, value, icon, showChevron);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListItem)) {
            return false;
        }
        ListItem listItem = (ListItem) other;
        return Intrinsics.areEqual(this.label, listItem.label) && Intrinsics.areEqual(this.subtext, listItem.subtext) && Intrinsics.areEqual(this.value, listItem.value) && Intrinsics.areEqual(this.icon, listItem.icon) && this.showChevron == listItem.showChevron;
    }

    public final MeridianIconDetails getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getShowChevron() {
        return this.showChevron;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.subtext;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MeridianIconDetails meridianIconDetails = this.icon;
        return Boolean.hashCode(this.showChevron) + ((iHashCode3 + (meridianIconDetails != null ? meridianIconDetails.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.label;
        String str2 = this.subtext;
        String str3 = this.value;
        MeridianIconDetails meridianIconDetails = this.icon;
        boolean z2 = this.showChevron;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ListItem(label=", str, ", subtext=", str2, ", value=");
        sbM.append(str3);
        sbM.append(", icon=");
        sbM.append(meridianIconDetails);
        sbM.append(", showChevron=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
