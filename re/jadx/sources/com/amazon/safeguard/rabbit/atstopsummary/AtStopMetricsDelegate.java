package com.amazon.safeguard.rabbit.atstopsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopMetricsDelegate.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopMetricsDelegate;", "", "logSummaryLoaderShown", "", "logSummaryLoaderDismissed", "logSummaryLoaderTimedOut", "logSummaryPageFailure", "logSummaryPageShown", "uuid", "", "logSummaryPageDismissed", "logSummaryPageForeground", "logSummaryPageBackground", "logSummaryEnforcementsRead", "logSummaryCheckboxTapped", "selected", "", "logSummaryContinue", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AtStopMetricsDelegate {

    /* JADX INFO: compiled from: AtStopMetricsDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void logSummaryCheckboxTapped(AtStopMetricsDelegate atStopMetricsDelegate, String uuid, boolean z2) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryCheckboxTapped(uuid, z2);
        }

        @Deprecated
        public static void logSummaryContinue(AtStopMetricsDelegate atStopMetricsDelegate, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryContinue(uuid);
        }

        @Deprecated
        public static void logSummaryEnforcementsRead(AtStopMetricsDelegate atStopMetricsDelegate, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryEnforcementsRead(uuid);
        }

        @Deprecated
        public static void logSummaryLoaderDismissed(AtStopMetricsDelegate atStopMetricsDelegate) {
            AtStopMetricsDelegate.super.logSummaryLoaderDismissed();
        }

        @Deprecated
        public static void logSummaryLoaderShown(AtStopMetricsDelegate atStopMetricsDelegate) {
            AtStopMetricsDelegate.super.logSummaryLoaderShown();
        }

        @Deprecated
        public static void logSummaryLoaderTimedOut(AtStopMetricsDelegate atStopMetricsDelegate) {
            AtStopMetricsDelegate.super.logSummaryLoaderTimedOut();
        }

        @Deprecated
        public static void logSummaryPageBackground(AtStopMetricsDelegate atStopMetricsDelegate, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryPageBackground(uuid);
        }

        @Deprecated
        public static void logSummaryPageDismissed(AtStopMetricsDelegate atStopMetricsDelegate, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryPageDismissed(uuid);
        }

        @Deprecated
        public static void logSummaryPageFailure(AtStopMetricsDelegate atStopMetricsDelegate) {
            AtStopMetricsDelegate.super.logSummaryPageFailure();
        }

        @Deprecated
        public static void logSummaryPageForeground(AtStopMetricsDelegate atStopMetricsDelegate, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryPageForeground(uuid);
        }

        @Deprecated
        public static void logSummaryPageShown(AtStopMetricsDelegate atStopMetricsDelegate, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            AtStopMetricsDelegate.super.logSummaryPageShown(uuid);
        }
    }

    default void logSummaryCheckboxTapped(String uuid, boolean selected) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    default void logSummaryContinue(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    default void logSummaryEnforcementsRead(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    default void logSummaryLoaderDismissed() {
    }

    default void logSummaryLoaderShown() {
    }

    default void logSummaryLoaderTimedOut() {
    }

    default void logSummaryPageBackground(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    default void logSummaryPageDismissed(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    default void logSummaryPageFailure() {
    }

    default void logSummaryPageForeground(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }

    default void logSummaryPageShown(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
    }
}
