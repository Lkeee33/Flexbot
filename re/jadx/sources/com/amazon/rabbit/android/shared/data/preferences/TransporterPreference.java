package com.amazon.rabbit.android.shared.data.preferences;

/* JADX INFO: loaded from: classes11.dex */
public enum TransporterPreference {
    SHOW_ARRIVAL_SCAN_INSTRUCTIONS_FTUX(true),
    SHOW_AMAZON_ACCESS_FTUX(true),
    SHOW_SKIP_STOPS_DIALOG(true);

    public final boolean defaultValue;

    TransporterPreference(boolean z2) {
        this.defaultValue = z2;
    }
}
