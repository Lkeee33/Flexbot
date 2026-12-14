package com.amazon.rabbit.android.onroad.core.packages;

import android.text.Spanned;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/SpannedStringTextRow;", "Lcom/amazon/rabbit/android/onroad/core/packages/PlainTextRow;", "spanned", "Landroid/text/Spanned;", "<init>", "(Landroid/text/Spanned;)V", "getSpanned", "()Landroid/text/Spanned;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpannedStringTextRow implements PlainTextRow {
    private final Spanned spanned;

    public SpannedStringTextRow(Spanned spanned) {
        Intrinsics.checkNotNullParameter(spanned, "spanned");
        this.spanned = spanned;
    }

    public static /* synthetic */ SpannedStringTextRow copy$default(SpannedStringTextRow spannedStringTextRow, Spanned spanned, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            spanned = spannedStringTextRow.spanned;
        }
        return spannedStringTextRow.copy(spanned);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Spanned getSpanned() {
        return this.spanned;
    }

    public final SpannedStringTextRow copy(Spanned spanned) {
        Intrinsics.checkNotNullParameter(spanned, "spanned");
        return new SpannedStringTextRow(spanned);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SpannedStringTextRow) && Intrinsics.areEqual(this.spanned, ((SpannedStringTextRow) other).spanned);
    }

    public final Spanned getSpanned() {
        return this.spanned;
    }

    public int hashCode() {
        return this.spanned.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof SpannedStringTextRow) && Intrinsics.areEqual(this.spanned, ((SpannedStringTextRow) other).spanned);
    }

    public String toString() {
        return "SpannedStringTextRow(spanned=" + ((Object) this.spanned) + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
