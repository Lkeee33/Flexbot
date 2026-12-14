package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import androidx.annotation.DrawableRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsTreeRows.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsStatusRow;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsRowWrapper;", "drawableRes", "", "udsRowContent", "Lcom/amazon/treeadapter/TreeNodeValue;", "<init>", "(ILcom/amazon/treeadapter/TreeNodeValue;)V", "getDrawableRes", "()I", "getUdsRowContent", "()Lcom/amazon/treeadapter/TreeNodeValue;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UdsStatusRow implements UdsRowWrapper {
    private final int drawableRes;
    private final TreeNodeValue udsRowContent;

    public UdsStatusRow(@DrawableRes int i2, TreeNodeValue udsRowContent) {
        Intrinsics.checkNotNullParameter(udsRowContent, "udsRowContent");
        this.drawableRes = i2;
        this.udsRowContent = udsRowContent;
    }

    public static /* synthetic */ UdsStatusRow copy$default(UdsStatusRow udsStatusRow, int i2, TreeNodeValue treeNodeValue, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = udsStatusRow.drawableRes;
        }
        if ((i3 & 2) != 0) {
            treeNodeValue = udsStatusRow.udsRowContent;
        }
        return udsStatusRow.copy(i2, treeNodeValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TreeNodeValue getUdsRowContent() {
        return this.udsRowContent;
    }

    public final UdsStatusRow copy(@DrawableRes int drawableRes, TreeNodeValue udsRowContent) {
        Intrinsics.checkNotNullParameter(udsRowContent, "udsRowContent");
        return new UdsStatusRow(drawableRes, udsRowContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UdsStatusRow)) {
            return false;
        }
        UdsStatusRow udsStatusRow = (UdsStatusRow) other;
        return this.drawableRes == udsStatusRow.drawableRes && Intrinsics.areEqual(this.udsRowContent, udsStatusRow.udsRowContent);
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.UdsRowWrapper
    public TreeNodeValue getUdsRowContent() {
        return this.udsRowContent;
    }

    public int hashCode() {
        return this.udsRowContent.hashCode() + (Integer.hashCode(this.drawableRes) * 31);
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.UdsRowWrapper, com.amazon.treeadapter.TreeNodeValue
    public /* bridge */ boolean isSameItemAs(Object obj) {
        return super.isSameItemAs(obj);
    }

    public String toString() {
        return "UdsStatusRow(drawableRes=" + this.drawableRes + ", udsRowContent=" + this.udsRowContent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
