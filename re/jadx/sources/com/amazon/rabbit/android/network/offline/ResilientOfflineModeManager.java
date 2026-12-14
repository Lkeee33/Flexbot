package com.amazon.rabbit.android.network.offline;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.time.Instant;

/* JADX INFO: compiled from: ResilientOfflineModeManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u0014\u0015J\u001a\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u001c\u0010\f\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000f\u0010\u0010\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/network/offline/ResilientOfflineModeManager;", "", "enterOfflineMode", "", "reason", "Lcom/amazon/rabbit/android/network/offline/ResilientOfflineModeManager$EnterReason;", "lseId", "", "endTime", "Lkotlin/time/Instant;", "exitOfflineMode", "Lcom/amazon/rabbit/android/network/offline/ResilientOfflineModeManager$ExitReason;", "setEvaluateLseModeCallback", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "onLseNotificationReceived", "getDefaultOfflineDuration", "Lkotlin/time/Duration;", "getDefaultOfflineDuration-UwyO8pc", "()J", "EnterReason", "ExitReason", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResilientOfflineModeManager {

    /* JADX INFO: compiled from: ResilientOfflineModeManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: ResilientOfflineModeManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/network/offline/ResilientOfflineModeManager$EnterReason;", "", "<init>", "(Ljava/lang/String;I)V", "LSE", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum EnterReason {
        LSE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnterReason> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ResilientOfflineModeManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/network/offline/ResilientOfflineModeManager$ExitReason;", "", "<init>", "(Ljava/lang/String;I)V", "ROUTE_COMPLETION", "LSE_ENDED", "USER_ACTION", "LSE_TIMER_EXPIRED", "USER_LOGGED_OUT", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ExitReason {
        ROUTE_COMPLETION,
        LSE_ENDED,
        USER_ACTION,
        LSE_TIMER_EXPIRED,
        USER_LOGGED_OUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ExitReason> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ void enterOfflineMode$default(ResilientOfflineModeManager resilientOfflineModeManager, EnterReason enterReason, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterOfflineMode");
        }
        if ((i2 & 1) != 0) {
            enterReason = EnterReason.LSE;
        }
        resilientOfflineModeManager.enterOfflineMode(enterReason, str);
    }

    void enterOfflineMode(EnterReason reason, String lseId);

    void enterOfflineMode(EnterReason reason, String lseId, Instant endTime);

    void exitOfflineMode(ExitReason reason);

    /* JADX INFO: renamed from: getDefaultOfflineDuration-UwyO8pc */
    long mo16906getDefaultOfflineDurationUwyO8pc();

    void onLseNotificationReceived(String lseId);

    void setEvaluateLseModeCallback(Function1<? super String, Unit> callback);
}
