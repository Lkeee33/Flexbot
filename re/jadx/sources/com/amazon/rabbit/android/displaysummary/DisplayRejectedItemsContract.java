package com.amazon.rabbit.android.displaysummary;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayRejectedItemsContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsContract;", "", "itemDisplayResources", "Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;", "valueDisplayResources", "trIdsToReview", "", "", "<init>", "(Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;Ljava/util/List;)V", "getItemDisplayResources", "()Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;", "getValueDisplayResources", "getTrIdsToReview", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayRejectedItemsContract {
    private final TextDisplayResources itemDisplayResources;
    private final List<String> trIdsToReview;
    private final TextDisplayResources valueDisplayResources;

    public DisplayRejectedItemsContract(TextDisplayResources itemDisplayResources, TextDisplayResources valueDisplayResources, List<String> trIdsToReview) {
        Intrinsics.checkNotNullParameter(itemDisplayResources, "itemDisplayResources");
        Intrinsics.checkNotNullParameter(valueDisplayResources, "valueDisplayResources");
        Intrinsics.checkNotNullParameter(trIdsToReview, "trIdsToReview");
        this.itemDisplayResources = itemDisplayResources;
        this.valueDisplayResources = valueDisplayResources;
        this.trIdsToReview = trIdsToReview;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisplayRejectedItemsContract copy$default(DisplayRejectedItemsContract displayRejectedItemsContract, TextDisplayResources textDisplayResources, TextDisplayResources textDisplayResources2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textDisplayResources = displayRejectedItemsContract.itemDisplayResources;
        }
        if ((i2 & 2) != 0) {
            textDisplayResources2 = displayRejectedItemsContract.valueDisplayResources;
        }
        if ((i2 & 4) != 0) {
            list = displayRejectedItemsContract.trIdsToReview;
        }
        return displayRejectedItemsContract.copy(textDisplayResources, textDisplayResources2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextDisplayResources getItemDisplayResources() {
        return this.itemDisplayResources;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextDisplayResources getValueDisplayResources() {
        return this.valueDisplayResources;
    }

    public final List<String> component3() {
        return this.trIdsToReview;
    }

    public final DisplayRejectedItemsContract copy(TextDisplayResources itemDisplayResources, TextDisplayResources valueDisplayResources, List<String> trIdsToReview) {
        Intrinsics.checkNotNullParameter(itemDisplayResources, "itemDisplayResources");
        Intrinsics.checkNotNullParameter(valueDisplayResources, "valueDisplayResources");
        Intrinsics.checkNotNullParameter(trIdsToReview, "trIdsToReview");
        return new DisplayRejectedItemsContract(itemDisplayResources, valueDisplayResources, trIdsToReview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayRejectedItemsContract)) {
            return false;
        }
        DisplayRejectedItemsContract displayRejectedItemsContract = (DisplayRejectedItemsContract) other;
        return Intrinsics.areEqual(this.itemDisplayResources, displayRejectedItemsContract.itemDisplayResources) && Intrinsics.areEqual(this.valueDisplayResources, displayRejectedItemsContract.valueDisplayResources) && Intrinsics.areEqual(this.trIdsToReview, displayRejectedItemsContract.trIdsToReview);
    }

    public final TextDisplayResources getItemDisplayResources() {
        return this.itemDisplayResources;
    }

    public final List<String> getTrIdsToReview() {
        return this.trIdsToReview;
    }

    public final TextDisplayResources getValueDisplayResources() {
        return this.valueDisplayResources;
    }

    public int hashCode() {
        return this.trIdsToReview.hashCode() + ((this.valueDisplayResources.hashCode() + (this.itemDisplayResources.hashCode() * 31)) * 31);
    }

    public String toString() {
        TextDisplayResources textDisplayResources = this.itemDisplayResources;
        TextDisplayResources textDisplayResources2 = this.valueDisplayResources;
        List<String> list = this.trIdsToReview;
        StringBuilder sb = new StringBuilder("DisplayRejectedItemsContract(itemDisplayResources=");
        sb.append(textDisplayResources);
        sb.append(", valueDisplayResources=");
        sb.append(textDisplayResources2);
        sb.append(", trIdsToReview=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
