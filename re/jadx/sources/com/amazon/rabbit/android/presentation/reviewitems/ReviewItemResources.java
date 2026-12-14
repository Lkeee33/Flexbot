package com.amazon.rabbit.android.presentation.reviewitems;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewItemsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/ReviewItemResources;", "", "titleText", "", "subTitleText", "continueButton", "Lcom/amazon/rabbit/android/presentation/reviewitems/ReviewItemsContinueButton;", "rejectItemSummaryText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/reviewitems/ReviewItemsContinueButton;Ljava/lang/String;)V", "getTitleText", "()Ljava/lang/String;", "getSubTitleText", "getContinueButton", "()Lcom/amazon/rabbit/android/presentation/reviewitems/ReviewItemsContinueButton;", "getRejectItemSummaryText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewItemResources {
    public static final int $stable = 0;
    private final ReviewItemsContinueButton continueButton;
    private final String rejectItemSummaryText;
    private final String subTitleText;
    private final String titleText;

    public ReviewItemResources(String titleText, String subTitleText, ReviewItemsContinueButton continueButton, String rejectItemSummaryText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subTitleText, "subTitleText");
        Intrinsics.checkNotNullParameter(continueButton, "continueButton");
        Intrinsics.checkNotNullParameter(rejectItemSummaryText, "rejectItemSummaryText");
        this.titleText = titleText;
        this.subTitleText = subTitleText;
        this.continueButton = continueButton;
        this.rejectItemSummaryText = rejectItemSummaryText;
    }

    public static /* synthetic */ ReviewItemResources copy$default(ReviewItemResources reviewItemResources, String str, String str2, ReviewItemsContinueButton reviewItemsContinueButton, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reviewItemResources.titleText;
        }
        if ((i2 & 2) != 0) {
            str2 = reviewItemResources.subTitleText;
        }
        if ((i2 & 4) != 0) {
            reviewItemsContinueButton = reviewItemResources.continueButton;
        }
        if ((i2 & 8) != 0) {
            str3 = reviewItemResources.rejectItemSummaryText;
        }
        return reviewItemResources.copy(str, str2, reviewItemsContinueButton, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitleText() {
        return this.subTitleText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReviewItemsContinueButton getContinueButton() {
        return this.continueButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRejectItemSummaryText() {
        return this.rejectItemSummaryText;
    }

    public final ReviewItemResources copy(String titleText, String subTitleText, ReviewItemsContinueButton continueButton, String rejectItemSummaryText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subTitleText, "subTitleText");
        Intrinsics.checkNotNullParameter(continueButton, "continueButton");
        Intrinsics.checkNotNullParameter(rejectItemSummaryText, "rejectItemSummaryText");
        return new ReviewItemResources(titleText, subTitleText, continueButton, rejectItemSummaryText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewItemResources)) {
            return false;
        }
        ReviewItemResources reviewItemResources = (ReviewItemResources) other;
        return Intrinsics.areEqual(this.titleText, reviewItemResources.titleText) && Intrinsics.areEqual(this.subTitleText, reviewItemResources.subTitleText) && Intrinsics.areEqual(this.continueButton, reviewItemResources.continueButton) && Intrinsics.areEqual(this.rejectItemSummaryText, reviewItemResources.rejectItemSummaryText);
    }

    public final ReviewItemsContinueButton getContinueButton() {
        return this.continueButton;
    }

    public final String getRejectItemSummaryText() {
        return this.rejectItemSummaryText;
    }

    public final String getSubTitleText() {
        return this.subTitleText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public int hashCode() {
        return this.rejectItemSummaryText.hashCode() + ((this.continueButton.hashCode() + c$$ExternalSyntheticOutline0.m(this.titleText.hashCode() * 31, 31, this.subTitleText)) * 31);
    }

    public String toString() {
        String str = this.titleText;
        String str2 = this.subTitleText;
        ReviewItemsContinueButton reviewItemsContinueButton = this.continueButton;
        String str3 = this.rejectItemSummaryText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ReviewItemResources(titleText=", str, ", subTitleText=", str2, ", continueButton=");
        sbM.append(reviewItemsContinueButton);
        sbM.append(", rejectItemSummaryText=");
        sbM.append(str3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
