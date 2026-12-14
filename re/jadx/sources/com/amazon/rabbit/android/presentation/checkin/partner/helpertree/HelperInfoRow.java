package com.amazon.rabbit.android.presentation.checkin.partner.helpertree;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperTreeManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/helpertree/HelperInfoRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "helperSessionId", "", "title", "caption", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHelperSessionId", "()Ljava/lang/String;", "getTitle", "getCaption", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HelperInfoRow implements TreeNodeValue {
    public static final int $stable = 0;
    private final String caption;
    private final String helperSessionId;
    private final String title;

    public HelperInfoRow(String helperSessionId, String title, String caption) {
        Intrinsics.checkNotNullParameter(helperSessionId, "helperSessionId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(caption, "caption");
        this.helperSessionId = helperSessionId;
        this.title = title;
        this.caption = caption;
    }

    public static /* synthetic */ HelperInfoRow copy$default(HelperInfoRow helperInfoRow, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = helperInfoRow.helperSessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = helperInfoRow.title;
        }
        if ((i2 & 4) != 0) {
            str3 = helperInfoRow.caption;
        }
        return helperInfoRow.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHelperSessionId() {
        return this.helperSessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    public final HelperInfoRow copy(String helperSessionId, String title, String caption) {
        Intrinsics.checkNotNullParameter(helperSessionId, "helperSessionId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(caption, "caption");
        return new HelperInfoRow(helperSessionId, title, caption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperInfoRow)) {
            return false;
        }
        HelperInfoRow helperInfoRow = (HelperInfoRow) other;
        return Intrinsics.areEqual(this.helperSessionId, helperInfoRow.helperSessionId) && Intrinsics.areEqual(this.title, helperInfoRow.title) && Intrinsics.areEqual(this.caption, helperInfoRow.caption);
    }

    public final String getCaption() {
        return this.caption;
    }

    public final String getHelperSessionId() {
        return this.helperSessionId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.caption.hashCode() + c$$ExternalSyntheticOutline0.m(this.helperSessionId.hashCode() * 31, 31, this.title);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof HelperInfoRow) && Intrinsics.areEqual(this.helperSessionId, ((HelperInfoRow) other).helperSessionId);
    }

    public String toString() {
        String str = this.helperSessionId;
        String str2 = this.title;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("HelperInfoRow(helperSessionId=", str, ", title=", str2, ", caption="), this.caption, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
