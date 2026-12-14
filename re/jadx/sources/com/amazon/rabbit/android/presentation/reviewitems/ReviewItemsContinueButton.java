package com.amazon.rabbit.android.presentation.reviewitems;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewItemsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/ReviewItemsContinueButton;", "", "deliverItemsText", "", "rejectItemsText", "rejectAllItemsText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeliverItemsText", "()Ljava/lang/String;", "getRejectItemsText", "getRejectAllItemsText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewItemsContinueButton {
    public static final int $stable = 0;
    private final String deliverItemsText;
    private final String rejectAllItemsText;
    private final String rejectItemsText;

    public ReviewItemsContinueButton(String deliverItemsText, String rejectItemsText, String rejectAllItemsText) {
        Intrinsics.checkNotNullParameter(deliverItemsText, "deliverItemsText");
        Intrinsics.checkNotNullParameter(rejectItemsText, "rejectItemsText");
        Intrinsics.checkNotNullParameter(rejectAllItemsText, "rejectAllItemsText");
        this.deliverItemsText = deliverItemsText;
        this.rejectItemsText = rejectItemsText;
        this.rejectAllItemsText = rejectAllItemsText;
    }

    public static /* synthetic */ ReviewItemsContinueButton copy$default(ReviewItemsContinueButton reviewItemsContinueButton, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reviewItemsContinueButton.deliverItemsText;
        }
        if ((i2 & 2) != 0) {
            str2 = reviewItemsContinueButton.rejectItemsText;
        }
        if ((i2 & 4) != 0) {
            str3 = reviewItemsContinueButton.rejectAllItemsText;
        }
        return reviewItemsContinueButton.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeliverItemsText() {
        return this.deliverItemsText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRejectItemsText() {
        return this.rejectItemsText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRejectAllItemsText() {
        return this.rejectAllItemsText;
    }

    public final ReviewItemsContinueButton copy(String deliverItemsText, String rejectItemsText, String rejectAllItemsText) {
        Intrinsics.checkNotNullParameter(deliverItemsText, "deliverItemsText");
        Intrinsics.checkNotNullParameter(rejectItemsText, "rejectItemsText");
        Intrinsics.checkNotNullParameter(rejectAllItemsText, "rejectAllItemsText");
        return new ReviewItemsContinueButton(deliverItemsText, rejectItemsText, rejectAllItemsText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewItemsContinueButton)) {
            return false;
        }
        ReviewItemsContinueButton reviewItemsContinueButton = (ReviewItemsContinueButton) other;
        return Intrinsics.areEqual(this.deliverItemsText, reviewItemsContinueButton.deliverItemsText) && Intrinsics.areEqual(this.rejectItemsText, reviewItemsContinueButton.rejectItemsText) && Intrinsics.areEqual(this.rejectAllItemsText, reviewItemsContinueButton.rejectAllItemsText);
    }

    public final String getDeliverItemsText() {
        return this.deliverItemsText;
    }

    public final String getRejectAllItemsText() {
        return this.rejectAllItemsText;
    }

    public final String getRejectItemsText() {
        return this.rejectItemsText;
    }

    public int hashCode() {
        return this.rejectAllItemsText.hashCode() + c$$ExternalSyntheticOutline0.m(this.deliverItemsText.hashCode() * 31, 31, this.rejectItemsText);
    }

    public String toString() {
        String str = this.deliverItemsText;
        String str2 = this.rejectItemsText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ReviewItemsContinueButton(deliverItemsText=", str, ", rejectItemsText=", str2, ", rejectAllItemsText="), this.rejectAllItemsText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
