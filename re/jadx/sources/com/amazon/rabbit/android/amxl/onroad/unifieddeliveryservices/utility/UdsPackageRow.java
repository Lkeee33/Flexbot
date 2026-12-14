package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.DrawableRes;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsTreeRows.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsPackageRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "packageId", "", "drawableRes", "", MetricsConstants.DESCRIPTION, "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/CharSequence;)V", "getPackageId", "()Ljava/lang/String;", "getDrawableRes", "()I", "getDescription", "getLabel", "()Ljava/lang/CharSequence;", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "component4", "copy", "equals", "hashCode", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UdsPackageRow implements TreeNodeValue {
    private final String description;
    private final int drawableRes;
    private final CharSequence label;
    private final String packageId;

    public UdsPackageRow(String packageId, @DrawableRes int i2, String description, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(description, "description");
        this.packageId = packageId;
        this.drawableRes = i2;
        this.description = description;
        this.label = charSequence;
    }

    public static /* synthetic */ UdsPackageRow copy$default(UdsPackageRow udsPackageRow, String str, int i2, String str2, CharSequence charSequence, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = udsPackageRow.packageId;
        }
        if ((i3 & 2) != 0) {
            i2 = udsPackageRow.drawableRes;
        }
        if ((i3 & 4) != 0) {
            str2 = udsPackageRow.description;
        }
        if ((i3 & 8) != 0) {
            charSequence = udsPackageRow.label;
        }
        return udsPackageRow.copy(str, i2, str2, charSequence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    public final UdsPackageRow copy(String packageId, @DrawableRes int drawableRes, String description, CharSequence label) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(description, "description");
        return new UdsPackageRow(packageId, drawableRes, description, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UdsPackageRow)) {
            return false;
        }
        UdsPackageRow udsPackageRow = (UdsPackageRow) other;
        return Intrinsics.areEqual(this.packageId, udsPackageRow.packageId) && this.drawableRes == udsPackageRow.drawableRes && Intrinsics.areEqual(this.description, udsPackageRow.description) && Intrinsics.areEqual(this.label, udsPackageRow.label);
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.drawableRes, this.packageId.hashCode() * 31, 31), 31, this.description);
        CharSequence charSequence = this.label;
        return iM + (charSequence == null ? 0 : charSequence.hashCode());
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof UdsPackageRow) && Intrinsics.areEqual(this.packageId, ((UdsPackageRow) other).packageId);
    }

    public String toString() {
        String str = this.packageId;
        int i2 = this.drawableRes;
        String str2 = this.description;
        CharSequence charSequence = this.label;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "UdsPackageRow(packageId=", str, ", drawableRes=", ", description=");
        sbM.append(str2);
        sbM.append(", label=");
        sbM.append((Object) charSequence);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
