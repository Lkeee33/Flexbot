package com.amazon.rabbit.android.onroad.core.packages;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.DrawableRes;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/SpooRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "spooId", "", "drawableRes", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSpooId", "()Ljava/lang/String;", "getDrawableRes", "()I", "getLabel", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpooRow implements TreeNodeValue {
    private final int drawableRes;
    private final String label;
    private final String spooId;

    public SpooRow(String spooId, @DrawableRes int i2, String label) {
        Intrinsics.checkNotNullParameter(spooId, "spooId");
        Intrinsics.checkNotNullParameter(label, "label");
        this.spooId = spooId;
        this.drawableRes = i2;
        this.label = label;
    }

    public static /* synthetic */ SpooRow copy$default(SpooRow spooRow, String str, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = spooRow.spooId;
        }
        if ((i3 & 2) != 0) {
            i2 = spooRow.drawableRes;
        }
        if ((i3 & 4) != 0) {
            str2 = spooRow.label;
        }
        return spooRow.copy(str, i2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSpooId() {
        return this.spooId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final SpooRow copy(String spooId, @DrawableRes int drawableRes, String label) {
        Intrinsics.checkNotNullParameter(spooId, "spooId");
        Intrinsics.checkNotNullParameter(label, "label");
        return new SpooRow(spooId, drawableRes, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpooRow)) {
            return false;
        }
        SpooRow spooRow = (SpooRow) other;
        return Intrinsics.areEqual(this.spooId, spooRow.spooId) && this.drawableRes == spooRow.drawableRes && Intrinsics.areEqual(this.label, spooRow.label);
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSpooId() {
        return this.spooId;
    }

    public int hashCode() {
        return this.label.hashCode() + F$$ExternalSyntheticOutline0.m(this.drawableRes, this.spooId.hashCode() * 31, 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof SpooRow) && Intrinsics.areEqual(this.spooId, ((SpooRow) other).spooId);
    }

    public String toString() {
        String str = this.spooId;
        int i2 = this.drawableRes;
        return G$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "SpooRow(spooId=", str, ", drawableRes=", ", label="), this.label, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
