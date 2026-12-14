package com.amazon.rabbit.android.presentation.pickup.fsm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FSMPickupInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMMetricUIElement;", "", "metricName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetricName", "()Ljava/lang/String;", "FSM_START_SHOPPING_BUTTON", "FSM_CONTINUE_SHOPPING_BUTTON", "FSM_REFRESH_BUTTON", "FSM_DONE_SHOPPING_BUTTON", "FSM_SCAN_PACKAGES_BUTTON", "FSM_INSTALL_SHOPPING_APP", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FSMMetricUIElement {
    FSM_START_SHOPPING_BUTTON("fsm_start_shopping_button"),
    FSM_CONTINUE_SHOPPING_BUTTON("fsm_continue_shopping_button"),
    FSM_REFRESH_BUTTON("fsm_refresh_button"),
    FSM_DONE_SHOPPING_BUTTON("fsm_done_shopping_button"),
    FSM_SCAN_PACKAGES_BUTTON("fsm_scan_packages_button"),
    FSM_INSTALL_SHOPPING_APP("fsm_install_shopping_app");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String metricName;

    FSMMetricUIElement(String str) {
        this.metricName = str;
    }

    public static EnumEntries<FSMMetricUIElement> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricName() {
        return this.metricName;
    }
}
