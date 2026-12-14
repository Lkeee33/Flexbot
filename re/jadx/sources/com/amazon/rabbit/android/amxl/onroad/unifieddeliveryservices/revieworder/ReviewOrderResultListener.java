package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.revieworder;

import kotlin.Metadata;

/* JADX INFO: compiled from: ReviewOrderInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/revieworder/ReviewOrderResultListener;", "", "onBricResume", "", "onBricPause", "onReviewOrderComplete", "onHelpOptionClicked", "tag", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReviewOrderResultListener {
    void onBricPause();

    void onBricResume();

    void onHelpOptionClicked(String tag);

    void onReviewOrderComplete();
}
