package com.amazon.flex.scheduling.instantoffers.ui.reach;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferReachBinder.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/reach/InstantOfferReachViews;", "", "recenterButton", "Landroid/view/View;", "healthChip", "Lcom/amazon/flex/scheduling/instantoffers/ui/reach/LocationHealthChipView;", "alertParent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/View;Lcom/amazon/flex/scheduling/instantoffers/ui/reach/LocationHealthChipView;Landroid/view/ViewGroup;)V", "getRecenterButton", "()Landroid/view/View;", "getHealthChip", "()Lcom/amazon/flex/scheduling/instantoffers/ui/reach/LocationHealthChipView;", "getAlertParent", "()Landroid/view/ViewGroup;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstantOfferReachViews {
    public static final int $stable = 8;
    private final ViewGroup alertParent;
    private final LocationHealthChipView healthChip;
    private final View recenterButton;

    public InstantOfferReachViews(View recenterButton, LocationHealthChipView healthChip, ViewGroup alertParent) {
        Intrinsics.checkNotNullParameter(recenterButton, "recenterButton");
        Intrinsics.checkNotNullParameter(healthChip, "healthChip");
        Intrinsics.checkNotNullParameter(alertParent, "alertParent");
        this.recenterButton = recenterButton;
        this.healthChip = healthChip;
        this.alertParent = alertParent;
    }

    public final ViewGroup getAlertParent() {
        return this.alertParent;
    }

    public final LocationHealthChipView getHealthChip() {
        return this.healthChip;
    }

    public final View getRecenterButton() {
        return this.recenterButton;
    }
}
