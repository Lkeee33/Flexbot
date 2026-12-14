package com.amazon.rabbit.android.onroad.core.presentation.renderablelistrendering;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectableRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0001HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/presentation/renderablelistrendering/CheckBoxRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "isChecked", "", "checkBoxId", "", "rowContent", "<init>", "(ZLjava/lang/String;Lcom/amazon/treeadapter/TreeNodeValue;)V", "()Z", "setChecked", "(Z)V", "getCheckBoxId", "()Ljava/lang/String;", "getRowContent", "()Lcom/amazon/treeadapter/TreeNodeValue;", "isSameItemAs", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckBoxRow implements TreeNodeValue {
    private final String checkBoxId;
    private boolean isChecked;
    private final TreeNodeValue rowContent;

    public CheckBoxRow(boolean z2, String checkBoxId, TreeNodeValue rowContent) {
        Intrinsics.checkNotNullParameter(checkBoxId, "checkBoxId");
        Intrinsics.checkNotNullParameter(rowContent, "rowContent");
        this.isChecked = z2;
        this.checkBoxId = checkBoxId;
        this.rowContent = rowContent;
    }

    public static /* synthetic */ CheckBoxRow copy$default(CheckBoxRow checkBoxRow, boolean z2, String str, TreeNodeValue treeNodeValue, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = checkBoxRow.isChecked;
        }
        if ((i2 & 2) != 0) {
            str = checkBoxRow.checkBoxId;
        }
        if ((i2 & 4) != 0) {
            treeNodeValue = checkBoxRow.rowContent;
        }
        return checkBoxRow.copy(z2, str, treeNodeValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCheckBoxId() {
        return this.checkBoxId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TreeNodeValue getRowContent() {
        return this.rowContent;
    }

    public final CheckBoxRow copy(boolean isChecked, String checkBoxId, TreeNodeValue rowContent) {
        Intrinsics.checkNotNullParameter(checkBoxId, "checkBoxId");
        Intrinsics.checkNotNullParameter(rowContent, "rowContent");
        return new CheckBoxRow(isChecked, checkBoxId, rowContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckBoxRow)) {
            return false;
        }
        CheckBoxRow checkBoxRow = (CheckBoxRow) other;
        return this.isChecked == checkBoxRow.isChecked && Intrinsics.areEqual(this.checkBoxId, checkBoxRow.checkBoxId) && Intrinsics.areEqual(this.rowContent, checkBoxRow.rowContent);
    }

    public final String getCheckBoxId() {
        return this.checkBoxId;
    }

    public final TreeNodeValue getRowContent() {
        return this.rowContent;
    }

    public int hashCode() {
        return this.rowContent.hashCode() + c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isChecked) * 31, 31, this.checkBoxId);
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof CheckBoxRow)) {
            return false;
        }
        CheckBoxRow checkBoxRow = (CheckBoxRow) other;
        return Intrinsics.areEqual(this.checkBoxId, checkBoxRow.checkBoxId) && this.rowContent.isSameItemAs(checkBoxRow.rowContent);
    }

    public final void setChecked(boolean z2) {
        this.isChecked = z2;
    }

    public String toString() {
        boolean z2 = this.isChecked;
        String str = this.checkBoxId;
        TreeNodeValue treeNodeValue = this.rowContent;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("CheckBoxRow(isChecked=", ", checkBoxId=", str, ", rowContent=", z2);
        sbM.append(treeNodeValue);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
