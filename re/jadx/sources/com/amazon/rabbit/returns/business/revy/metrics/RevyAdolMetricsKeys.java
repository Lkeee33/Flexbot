package com.amazon.rabbit.returns.business.revy.metrics;

import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper;
import com.amazon.rabbit.android.returns.revy.metrics.RevyADOLSharedMetricValues;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001:\u0011\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys;", "", "<init>", "()V", RevyAdolMetricsKeys.UNKNOWN_REVY_WORKFLOW, "", "DURATION_AVAILABLE_ATTRIBUTE", "DURATION_UNAVAILABLE", "UiElement", "DialogType", "PageLoaded", "Subtype", "DropOffBoundary", "EntryPoint", "FunnelStage", "DismissalChoice", "RtsInitiationSource", "ExpirySkipReason", "SyncOutcome", "RefreshTrigger", "RetrySource", "TimingSegment", "LoaderVariant", "ListState", "ShowMoreControl", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RevyAdolMetricsKeys {
    public static final String DURATION_AVAILABLE_ATTRIBUTE = "Duration_Available";
    public static final String DURATION_UNAVAILABLE = "false";
    public static final RevyAdolMetricsKeys INSTANCE = new RevyAdolMetricsKeys();
    public static final String UNKNOWN_REVY_WORKFLOW = "UNKNOWN_REVY_WORKFLOW";

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$DialogType;", "", "<init>", "()V", "FTUX", "", RevyAdolMetricsHelper.CONNECTIVITY_MODAL_TYPE, "RTS_CONFIRM", "CONFIRM", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DialogType {
        public static final String CONFIRM = "REVY_ADOL_CONFIRM";
        public static final String CONNECTIVITY = "REVY_ADOL_CONNECTIVITY";
        public static final String FTUX = "REVY_ADOL_FTUX";
        public static final DialogType INSTANCE = new DialogType();
        public static final String RTS_CONFIRM = "REVY_ADOL_RTS_CONFIRM";

        private DialogType() {
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$DismissalChoice;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "GOT_IT", "CLOSE_ICON", "OUTSIDE_TAP", "BACK_NAVIGATION", "CONFIRM", "NEVER_MIND", "RETURN_NOW", "RETURN_LATER", "RETRY", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DismissalChoice {
        GOT_IT("GOT_IT"),
        CLOSE_ICON("CLOSE_ICON"),
        OUTSIDE_TAP("OUTSIDE_TAP"),
        BACK_NAVIGATION("BACK_NAVIGATION"),
        CONFIRM("CONFIRM"),
        NEVER_MIND("NEVER_MIND"),
        RETURN_NOW("RETURN_NOW"),
        RETURN_LATER("RETURN_LATER"),
        RETRY("RETRY");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        DismissalChoice(String str) {
            this.value = str;
        }

        public static EnumEntries<DismissalChoice> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$DropOffBoundary;", "", "<init>", "()V", DropOffBoundary.AT_COUNTER_DROP_OFF, "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DropOffBoundary {
        public static final String AT_COUNTER_DROP_OFF = "AT_COUNTER_DROP_OFF";
        public static final DropOffBoundary INSTANCE = new DropOffBoundary();

        private DropOffBoundary() {
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$EntryPoint;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "END_BLOCK", LoadingGuidanceMetricsHelper.SWIPE_TO_FINISH, "UNKNOWN", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum EntryPoint {
        END_BLOCK("END_BLOCK"),
        SWIPE_TO_FINISH(LoadingGuidanceMetricsHelper.SWIPE_TO_FINISH),
        UNKNOWN("UNKNOWN");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        EntryPoint(String str) {
            this.value = str;
        }

        public static EnumEntries<EntryPoint> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$ExpirySkipReason;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "HANDLED_BY_OBSERVER", "OTHER", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ExpirySkipReason {
        HANDLED_BY_OBSERVER("HANDLED_BY_OBSERVER"),
        OTHER("OTHER");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ExpirySkipReason(String str) {
            this.value = str;
        }

        public static EnumEntries<ExpirySkipReason> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$FunnelStage;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FTUX_SHOWN", "SEARCH_STARTED", "SEARCH_RESULT", "ADOL_SELECTED", "ADOL_CONFIRMED", Subtype.ITINERARY_SYNCED, RevyADOLSharedMetricValues.DROP_OFF_COMPLETE, "EXIT_TO_STATION", "EXIT_TO_RETURN_LATER", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FunnelStage {
        FTUX_SHOWN("FTUX_SHOWN"),
        SEARCH_STARTED("SEARCH_STARTED"),
        SEARCH_RESULT("SEARCH_RESULT"),
        ADOL_SELECTED("ADOL_SELECTED"),
        ADOL_CONFIRMED("ADOL_CONFIRMED"),
        ITINERARY_SYNCED(Subtype.ITINERARY_SYNCED),
        DROP_OFF_COMPLETE(RevyADOLSharedMetricValues.DROP_OFF_COMPLETE),
        EXIT_TO_STATION("EXIT_TO_STATION"),
        EXIT_TO_RETURN_LATER("EXIT_TO_RETURN_LATER");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        FunnelStage(String str) {
            this.value = str;
        }

        public static EnumEntries<FunnelStage> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$ListState;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NON_EMPTY", "EMPTY_WITH_RTS_CARD", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ListState {
        NON_EMPTY("NON_EMPTY"),
        EMPTY_WITH_RTS_CARD("EMPTY_WITH_RTS_CARD");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ListState(String str) {
            this.value = str;
        }

        public static EnumEntries<ListState> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$LoaderVariant;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LOADER_ONLY", "LOADER_WITH_RTS_CARD", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LoaderVariant {
        LOADER_ONLY("LOADER_ONLY"),
        LOADER_WITH_RTS_CARD("LOADER_WITH_RTS_CARD");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        LoaderVariant(String str) {
            this.value = str;
        }

        public static EnumEntries<LoaderVariant> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$PageLoaded;", "", "<init>", "()V", "SEARCH_LOADER", "", "LIST", "FULL_LIST", "MAP", "SELECTION_LOADER", Subtype.SELECTION_SUCCESS, "SELECTION_ERROR", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PageLoaded {
        public static final String FULL_LIST = "REVY_ADOL_FULL_LIST";
        public static final PageLoaded INSTANCE = new PageLoaded();
        public static final String LIST = "REVY_ADOL_LIST";
        public static final String MAP = "REVY_ADOL_MAP";
        public static final String SEARCH_LOADER = "REVY_ADOL_SEARCH_LOADER";
        public static final String SELECTION_ERROR = "REVY_ADOL_SELECTION_ERROR";
        public static final String SELECTION_LOADER = "REVY_ADOL_SELECTION_LOADER";
        public static final String SELECTION_SUCCESS = "REVY_ADOL_SELECTION_SUCCESS";

        private PageLoaded() {
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$RefreshTrigger;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PERIODIC_TIMER", "FOREGROUND_RETURN", "RESERVE_FAILURE", "MANUAL_RETRY", "CONNECTIVITY_RETRY", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RefreshTrigger {
        PERIODIC_TIMER("PERIODIC_TIMER"),
        FOREGROUND_RETURN("FOREGROUND_RETURN"),
        RESERVE_FAILURE("RESERVE_FAILURE"),
        MANUAL_RETRY("MANUAL_RETRY"),
        CONNECTIVITY_RETRY("CONNECTIVITY_RETRY");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        RefreshTrigger(String str) {
            this.value = str;
        }

        public static EnumEntries<RefreshTrigger> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$RetrySource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ADOL_CLIENT", "NETWORK_SDK", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RetrySource {
        ADOL_CLIENT("ADOL_CLIENT"),
        NETWORK_SDK("NETWORK_SDK");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        RetrySource(String str) {
            this.value = str;
        }

        public static EnumEntries<RetrySource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$RtsInitiationSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CARD", "CALL_TO_ACTION", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RtsInitiationSource {
        CARD("CARD"),
        CALL_TO_ACTION("CALL_TO_ACTION");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        RtsInitiationSource(String str) {
            this.value = str;
        }

        public static EnumEntries<RtsInitiationSource> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$ShowMoreControl;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NEARBY_LOCATIONS", "CLOSE_LOCATIONS", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ShowMoreControl {
        NEARBY_LOCATIONS("NEARBY_LOCATIONS"),
        CLOSE_LOCATIONS("CLOSE_LOCATIONS");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ShowMoreControl(String str) {
            this.value = str;
        }

        public static EnumEntries<ShowMoreControl> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$Subtype;", "", "<init>", "()V", Subtype.CALL, "", Subtype.RESPONSE, Subtype.AUTO_RETRY, Subtype.ELIGIBILITY_EVALUATED, Subtype.SEARCH_REFRESH, Subtype.ROUTE_RENDERED, Subtype.ITINERARY_SYNC_STARTED, Subtype.ITINERARY_REFRESH, Subtype.ITINERARY_SYNCED, Subtype.ITINERARY_SYNC_TIMEOUT, Subtype.MAGIC_STOP_FALLBACK, Subtype.POST_SELECTION_MODE, Subtype.SELECTION_SUCCESS, Subtype.SELECTION_TO_SYNC, Subtype.SELECTION_TO_SYNC_ORPHAN, Subtype.TIMING_SEGMENT, Subtype.DROP_OFF_BOUNDARY, Subtype.EXPIRY_SCHEDULED, Subtype.EXPIRY_TRIGGERED, Subtype.EXPIRY_SKIPPED, Subtype.EXPIRY_POSTED, Subtype.EXPIRY_CANCELLED, "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Subtype {
        public static final String AUTO_RETRY = "AUTO_RETRY";
        public static final String CALL = "CALL";
        public static final String DROP_OFF_BOUNDARY = "DROP_OFF_BOUNDARY";
        public static final String ELIGIBILITY_EVALUATED = "ELIGIBILITY_EVALUATED";
        public static final String EXPIRY_CANCELLED = "EXPIRY_CANCELLED";
        public static final String EXPIRY_POSTED = "EXPIRY_POSTED";
        public static final String EXPIRY_SCHEDULED = "EXPIRY_SCHEDULED";
        public static final String EXPIRY_SKIPPED = "EXPIRY_SKIPPED";
        public static final String EXPIRY_TRIGGERED = "EXPIRY_TRIGGERED";
        public static final Subtype INSTANCE = new Subtype();
        public static final String ITINERARY_REFRESH = "ITINERARY_REFRESH";
        public static final String ITINERARY_SYNCED = "ITINERARY_SYNCED";
        public static final String ITINERARY_SYNC_STARTED = "ITINERARY_SYNC_STARTED";
        public static final String ITINERARY_SYNC_TIMEOUT = "ITINERARY_SYNC_TIMEOUT";
        public static final String MAGIC_STOP_FALLBACK = "MAGIC_STOP_FALLBACK";
        public static final String POST_SELECTION_MODE = "POST_SELECTION_MODE";
        public static final String RESPONSE = "RESPONSE";
        public static final String ROUTE_RENDERED = "ROUTE_RENDERED";
        public static final String SEARCH_REFRESH = "SEARCH_REFRESH";
        public static final String SELECTION_SUCCESS = "SELECTION_SUCCESS";
        public static final String SELECTION_TO_SYNC = "SELECTION_TO_SYNC";
        public static final String SELECTION_TO_SYNC_ORPHAN = "SELECTION_TO_SYNC_ORPHAN";
        public static final String TIMING_SEGMENT = "TIMING_SEGMENT";

        private Subtype() {
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$SyncOutcome;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SYNC_SUCCEEDED", "SYNC_FAILED", "SYNC_ABANDONED", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SyncOutcome {
        SYNC_SUCCEEDED("SYNC_SUCCEEDED"),
        SYNC_FAILED("SYNC_FAILED"),
        SYNC_ABANDONED("SYNC_ABANDONED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        SyncOutcome(String str) {
            this.value = str;
        }

        public static EnumEntries<SyncOutcome> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$TimingSegment;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LIST_LOADED_TO_SELECT_CTA", "SELECT_CTA_TO_CONFIRM", "SELECTION_SUCCESS_TO_ITINERARY_SYNCED", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TimingSegment {
        LIST_LOADED_TO_SELECT_CTA("LIST_LOADED_TO_SELECT_CTA"),
        SELECT_CTA_TO_CONFIRM("SELECT_CTA_TO_CONFIRM"),
        SELECTION_SUCCESS_TO_ITINERARY_SYNCED("SELECTION_SUCCESS_TO_ITINERARY_SYNCED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        TimingSegment(String str) {
            this.value = str;
        }

        public static EnumEntries<TimingSegment> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RevyAdolMetricsKeys.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$UiElement;", "", "<init>", "()V", "FTUX", "", RevyAdolMetricsHelper.CONNECTIVITY_MODAL_TYPE, "CARD", "MAP_PIN", "SELECT_CTA", "SHOW_MORE", "RTS", "RTS_CONFIRM", "CONFIRM", TripSafetyMetricConstants.DISMISS_SOURCE_START_TRAVEL, "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UiElement {
        public static final String CARD = "REVY_ADOL_CARD";
        public static final String CONFIRM = "REVY_ADOL_CONFIRM";
        public static final String CONNECTIVITY = "REVY_ADOL_CONNECTIVITY";
        public static final String FTUX = "REVY_ADOL_FTUX";
        public static final UiElement INSTANCE = new UiElement();
        public static final String MAP_PIN = "REVY_ADOL_MAP_PIN";
        public static final String RTS = "REVY_ADOL_RTS";
        public static final String RTS_CONFIRM = "REVY_ADOL_RTS_CONFIRM";
        public static final String SELECT_CTA = "REVY_ADOL_SELECT_CTA";
        public static final String SHOW_MORE = "REVY_ADOL_SHOW_MORE";
        public static final String START_TRAVEL = "REVY_ADOL_START_TRAVEL";

        private UiElement() {
        }
    }

    private RevyAdolMetricsKeys() {
    }
}
