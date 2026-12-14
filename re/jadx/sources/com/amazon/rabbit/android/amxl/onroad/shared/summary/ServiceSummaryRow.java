package com.amazon.rabbit.android.amxl.onroad.shared.summary;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.DrawableRes;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceSummaryRow.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JB\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/shared/summary/ServiceSummaryRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "drawableRes", "", "primaryLabel", "", "secondaryLabel", "", "bottomDividerVisible", "", "isLast", "<init>", "(ILjava/lang/CharSequence;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "getDrawableRes", "()I", "getPrimaryLabel", "()Ljava/lang/CharSequence;", "getSecondaryLabel", "()Ljava/lang/String;", "getBottomDividerVisible", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Z", "isSameItemAs", "other", "", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/CharSequence;Ljava/lang/String;Ljava/lang/Boolean;Z)Lcom/amazon/rabbit/android/amxl/onroad/shared/summary/ServiceSummaryRow;", "equals", "hashCode", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceSummaryRow implements TreeNodeValue {
    private final Boolean bottomDividerVisible;
    private final int drawableRes;
    private final boolean isLast;
    private final CharSequence primaryLabel;
    private final String secondaryLabel;

    public ServiceSummaryRow(@DrawableRes int i2, CharSequence primaryLabel, String secondaryLabel, Boolean bool, boolean z2) {
        Intrinsics.checkNotNullParameter(primaryLabel, "primaryLabel");
        Intrinsics.checkNotNullParameter(secondaryLabel, "secondaryLabel");
        this.drawableRes = i2;
        this.primaryLabel = primaryLabel;
        this.secondaryLabel = secondaryLabel;
        this.bottomDividerVisible = bool;
        this.isLast = z2;
    }

    public /* synthetic */ ServiceSummaryRow(int i2, CharSequence charSequence, String str, Boolean bool, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, charSequence, str, (i3 & 8) != 0 ? Boolean.FALSE : bool, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ ServiceSummaryRow copy$default(ServiceSummaryRow serviceSummaryRow, int i2, CharSequence charSequence, String str, Boolean bool, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = serviceSummaryRow.drawableRes;
        }
        if ((i3 & 2) != 0) {
            charSequence = serviceSummaryRow.primaryLabel;
        }
        if ((i3 & 4) != 0) {
            str = serviceSummaryRow.secondaryLabel;
        }
        if ((i3 & 8) != 0) {
            bool = serviceSummaryRow.bottomDividerVisible;
        }
        if ((i3 & 16) != 0) {
            z2 = serviceSummaryRow.isLast;
        }
        boolean z3 = z2;
        String str2 = str;
        return serviceSummaryRow.copy(i2, charSequence, str2, bool, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getPrimaryLabel() {
        return this.primaryLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecondaryLabel() {
        return this.secondaryLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getBottomDividerVisible() {
        return this.bottomDividerVisible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLast() {
        return this.isLast;
    }

    public final ServiceSummaryRow copy(@DrawableRes int drawableRes, CharSequence primaryLabel, String secondaryLabel, Boolean bottomDividerVisible, boolean isLast) {
        Intrinsics.checkNotNullParameter(primaryLabel, "primaryLabel");
        Intrinsics.checkNotNullParameter(secondaryLabel, "secondaryLabel");
        return new ServiceSummaryRow(drawableRes, primaryLabel, secondaryLabel, bottomDividerVisible, isLast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceSummaryRow)) {
            return false;
        }
        ServiceSummaryRow serviceSummaryRow = (ServiceSummaryRow) other;
        return this.drawableRes == serviceSummaryRow.drawableRes && Intrinsics.areEqual(this.primaryLabel, serviceSummaryRow.primaryLabel) && Intrinsics.areEqual(this.secondaryLabel, serviceSummaryRow.secondaryLabel) && Intrinsics.areEqual(this.bottomDividerVisible, serviceSummaryRow.bottomDividerVisible) && this.isLast == serviceSummaryRow.isLast;
    }

    public final Boolean getBottomDividerVisible() {
        return this.bottomDividerVisible;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final CharSequence getPrimaryLabel() {
        return this.primaryLabel;
    }

    public final String getSecondaryLabel() {
        return this.secondaryLabel;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.primaryLabel.hashCode() + (Integer.hashCode(this.drawableRes) * 31)) * 31, 31, this.secondaryLabel);
        Boolean bool = this.bottomDividerVisible;
        return Boolean.hashCode(this.isLast) + ((iM + (bool == null ? 0 : bool.hashCode())) * 31);
    }

    public final boolean isLast() {
        return this.isLast;
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof ServiceSummaryRow)) {
            return false;
        }
        ServiceSummaryRow serviceSummaryRow = (ServiceSummaryRow) other;
        return Intrinsics.areEqual(this.primaryLabel, serviceSummaryRow.primaryLabel) && Intrinsics.areEqual(this.secondaryLabel, serviceSummaryRow.secondaryLabel) && this.drawableRes == serviceSummaryRow.drawableRes && Intrinsics.areEqual(this.bottomDividerVisible, serviceSummaryRow.bottomDividerVisible) && this.isLast == serviceSummaryRow.isLast;
    }

    public String toString() {
        int i2 = this.drawableRes;
        CharSequence charSequence = this.primaryLabel;
        String str = this.secondaryLabel;
        Boolean bool = this.bottomDividerVisible;
        boolean z2 = this.isLast;
        StringBuilder sb = new StringBuilder("ServiceSummaryRow(drawableRes=");
        sb.append(i2);
        sb.append(", primaryLabel=");
        sb.append((Object) charSequence);
        sb.append(", secondaryLabel=");
        DoubleList$$ExternalSyntheticOutline0.m(bool, str, ", bottomDividerVisible=", ", isLast=", sb);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
