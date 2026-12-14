package com.amazon.rabbit.android.presentation.pickup.fsm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FSMPickupInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMViewStateMetric;", "", "metricName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetricName", "()Ljava/lang/String;", "INITIAL", "INTERMEDIATE", "ORDER_PENDING", "ORDER_READY", "APP_NOT_INSTALLED", "LOADING", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FSMViewStateMetric {
    INITIAL("initial"),
    INTERMEDIATE("intermediate"),
    ORDER_PENDING("order_pending"),
    ORDER_READY("order_ready"),
    APP_NOT_INSTALLED("app_not_installed"),
    LOADING("loading");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String metricName;

    FSMViewStateMetric(String str) {
        this.metricName = str;
    }

    public static EnumEntries<FSMViewStateMetric> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricName() {
        return this.metricName;
    }
}
