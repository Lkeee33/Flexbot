package com.amazon.rabbit.unifiedpickups.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: DoorstepPickupProductDetailsGate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/gating/DoorstepPickupProductDetailsGate;", "", "isShowDoorstepPickupProductDetailsP1Enabled", "", "isShowDoorstepPickupProductDetailsP2Enabled", "isPhotoCaptureEnabled", "isUnattendedPickupEnabled", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DoorstepPickupProductDetailsGate {
    boolean isPhotoCaptureEnabled();

    boolean isShowDoorstepPickupProductDetailsP1Enabled();

    boolean isShowDoorstepPickupProductDetailsP2Enabled();

    boolean isUnattendedPickupEnabled();
}
