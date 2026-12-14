package com.amazon.rabbit.android.accessinformation.api.accessdialog.awareness;

import com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewFirstTimeHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OneClickAwarenessAnalyticsReporter.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J6\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J.\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/awareness/OneClickAwarenessAnalyticsReporter;", "", "createScreenDisplayedEvent", "", "stopId", "", "recordScreenDisplayedEvent", "recordScreenAccessAttemptFailure", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness;", "failReason", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/awareness/OneClickAwarenessAnalyticsReporter$ScreenAttemptFailReason;", "accessPointIds", "", WayfindingOverviewFirstTimeHelper.STOP_ARRIVAL_GUIDANCE_KEY_SUBSTOP_COUNT, "", "recordScreenAccessAttemptSuccess", "ScreenAttemptFailReason", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OneClickAwarenessAnalyticsReporter {

    /* JADX INFO: compiled from: OneClickAwarenessAnalyticsReporter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/awareness/OneClickAwarenessAnalyticsReporter$ScreenAttemptFailReason;", "", "reasonName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getReasonName", "()Ljava/lang/String;", "UnlockAlreadyPerformed", "AllAccessPointsUnavailable", "NoAccessPoints", "BusinessHoursBlocked", "AccessInformationAlreadyShown", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ScreenAttemptFailReason {
        UnlockAlreadyPerformed("unlock_already_clicked"),
        AllAccessPointsUnavailable("all_access_points_unavailable"),
        NoAccessPoints("no_access_points"),
        BusinessHoursBlocked("business_hours_blocked"),
        AccessInformationAlreadyShown("already_shown");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String reasonName;

        ScreenAttemptFailReason(String str) {
            this.reasonName = str;
        }

        public static EnumEntries<ScreenAttemptFailReason> getEntries() {
            return $ENTRIES;
        }

        public final String getReasonName() {
            return this.reasonName;
        }
    }

    void createScreenDisplayedEvent(String stopId);

    void recordScreenAccessAttemptFailure(String stopId, AmazonAccessIngressPoint.OneClickAccessAwareness ingressPoint, ScreenAttemptFailReason failReason, List<String> accessPointIds, int substopCount);

    void recordScreenAccessAttemptSuccess(String stopId, AmazonAccessIngressPoint.OneClickAccessAwareness ingressPoint, List<String> accessPointIds, int substopCount);

    void recordScreenDisplayedEvent();
}
