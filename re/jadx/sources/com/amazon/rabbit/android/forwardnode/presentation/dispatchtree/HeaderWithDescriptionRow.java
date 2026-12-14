package com.amazon.rabbit.android.forwardnode.presentation.dispatchtree;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DispatchTreeRows.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/dispatchtree/HeaderWithDescriptionRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "headerText", "", "descriptionText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getDescriptionText", "isSameItemAs", "", "other", "", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HeaderWithDescriptionRow implements TreeNodeValue {
    private final String descriptionText;
    private final String headerText;

    public HeaderWithDescriptionRow(String headerText, String descriptionText) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        this.headerText = headerText;
        this.descriptionText = descriptionText;
    }

    public static /* synthetic */ HeaderWithDescriptionRow copy$default(HeaderWithDescriptionRow headerWithDescriptionRow, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = headerWithDescriptionRow.headerText;
        }
        if ((i2 & 2) != 0) {
            str2 = headerWithDescriptionRow.descriptionText;
        }
        return headerWithDescriptionRow.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final HeaderWithDescriptionRow copy(String headerText, String descriptionText) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        return new HeaderWithDescriptionRow(headerText, descriptionText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderWithDescriptionRow)) {
            return false;
        }
        HeaderWithDescriptionRow headerWithDescriptionRow = (HeaderWithDescriptionRow) other;
        return Intrinsics.areEqual(this.headerText, headerWithDescriptionRow.headerText) && Intrinsics.areEqual(this.descriptionText, headerWithDescriptionRow.descriptionText);
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public int hashCode() {
        return this.descriptionText.hashCode() + (this.headerText.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof HeaderWithDescriptionRow) && Intrinsics.areEqual(this, other);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("HeaderWithDescriptionRow(headerText=", this.headerText, ", descriptionText=", this.descriptionText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
