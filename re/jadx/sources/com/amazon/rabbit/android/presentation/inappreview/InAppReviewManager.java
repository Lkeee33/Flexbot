package com.amazon.rabbit.android.presentation.inappreview;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: InAppReviewManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/inappreview/InAppReviewManager;", "", "startWaitTimer", "", "activity", "Landroid/app/Activity;", "stopWaitTimer", "InAppReviewTriggerPoint", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InAppReviewManager {

    /* JADX INFO: compiled from: InAppReviewManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/inappreview/InAppReviewManager$InAppReviewTriggerPoint;", "", "<init>", "(Ljava/lang/String;I)V", "DP_HOME_SCREEN", "DA_HOME_SCREEN", "DP_CHECKOUT_SCREEN", "DA_END_OF_BREAK_SCREEN", "OFFERS_SCREEN", "PAID_HOME_SCREEN", "EARNINGS_SCREEN", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InAppReviewTriggerPoint {
        DP_HOME_SCREEN,
        DA_HOME_SCREEN,
        DP_CHECKOUT_SCREEN,
        DA_END_OF_BREAK_SCREEN,
        OFFERS_SCREEN,
        PAID_HOME_SCREEN,
        EARNINGS_SCREEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<InAppReviewTriggerPoint> getEntries() {
            return $ENTRIES;
        }
    }

    void startWaitTimer(Activity activity);

    void stopWaitTimer(Activity activity);
}
