package com.amazon.rabbit.android.onroad.core.packages;

import androidx.annotation.StringRes;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/StringResTextRow;", "Lcom/amazon/rabbit/android/onroad/core/packages/PlainTextRow;", "id", "", "<init>", "(I)V", "getId", "()I", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StringResTextRow implements PlainTextRow {
    private final int id;

    public StringResTextRow(@StringRes int i2) {
        this.id = i2;
    }

    public static /* synthetic */ StringResTextRow copy$default(StringResTextRow stringResTextRow, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = stringResTextRow.id;
        }
        return stringResTextRow.copy(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final StringResTextRow copy(@StringRes int id) {
        return new StringResTextRow(id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StringResTextRow) && this.id == ((StringResTextRow) other).id;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return Integer.hashCode(this.id);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof StringResTextRow) && this.id == ((StringResTextRow) other).id;
    }

    public String toString() {
        return Transition$$ExternalSyntheticLambda2.m(this.id, "StringResTextRow(id=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
