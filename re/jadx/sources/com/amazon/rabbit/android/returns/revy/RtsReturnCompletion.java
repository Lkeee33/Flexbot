package com.amazon.rabbit.android.returns.revy;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RtsReturnCompletion.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/returns/revy/RtsReturnCompletion;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "returnedTransportRequestIds", "", "unreturnedItems", "Lcom/amazon/rabbit/android/returns/revy/RtsUnreturnedItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTimestamp", "()Ljava/lang/String;", "getReturnedTransportRequestIds", "()Ljava/util/List;", "getUnreturnedItems", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RtsReturnCompletion {
    public static final int $stable = 8;
    private final List<String> returnedTransportRequestIds;
    private final String timestamp;
    private final List<RtsUnreturnedItem> unreturnedItems;

    public RtsReturnCompletion(String timestamp, List<String> returnedTransportRequestIds, List<RtsUnreturnedItem> unreturnedItems) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(returnedTransportRequestIds, "returnedTransportRequestIds");
        Intrinsics.checkNotNullParameter(unreturnedItems, "unreturnedItems");
        this.timestamp = timestamp;
        this.returnedTransportRequestIds = returnedTransportRequestIds;
        this.unreturnedItems = unreturnedItems;
    }

    public /* synthetic */ RtsReturnCompletion(String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RtsReturnCompletion copy$default(RtsReturnCompletion rtsReturnCompletion, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rtsReturnCompletion.timestamp;
        }
        if ((i2 & 2) != 0) {
            list = rtsReturnCompletion.returnedTransportRequestIds;
        }
        if ((i2 & 4) != 0) {
            list2 = rtsReturnCompletion.unreturnedItems;
        }
        return rtsReturnCompletion.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final List<String> component2() {
        return this.returnedTransportRequestIds;
    }

    public final List<RtsUnreturnedItem> component3() {
        return this.unreturnedItems;
    }

    public final RtsReturnCompletion copy(String timestamp, List<String> returnedTransportRequestIds, List<RtsUnreturnedItem> unreturnedItems) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(returnedTransportRequestIds, "returnedTransportRequestIds");
        Intrinsics.checkNotNullParameter(unreturnedItems, "unreturnedItems");
        return new RtsReturnCompletion(timestamp, returnedTransportRequestIds, unreturnedItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RtsReturnCompletion)) {
            return false;
        }
        RtsReturnCompletion rtsReturnCompletion = (RtsReturnCompletion) other;
        return Intrinsics.areEqual(this.timestamp, rtsReturnCompletion.timestamp) && Intrinsics.areEqual(this.returnedTransportRequestIds, rtsReturnCompletion.returnedTransportRequestIds) && Intrinsics.areEqual(this.unreturnedItems, rtsReturnCompletion.unreturnedItems);
    }

    public final List<String> getReturnedTransportRequestIds() {
        return this.returnedTransportRequestIds;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final List<RtsUnreturnedItem> getUnreturnedItems() {
        return this.unreturnedItems;
    }

    public int hashCode() {
        return this.unreturnedItems.hashCode() + B$$ExternalSyntheticOutline0.m(this.timestamp.hashCode() * 31, 31, this.returnedTransportRequestIds);
    }

    public String toString() {
        String str = this.timestamp;
        List<String> list = this.returnedTransportRequestIds;
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("RtsReturnCompletion(timestamp=", str, ", returnedTransportRequestIds=", ", unreturnedItems=", list), this.unreturnedItems, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
