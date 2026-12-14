package com.squareup.workflow1.ui;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: TextControllerControlEditText.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TextControllerSubscription {
    public final TextController controller;
    public final Job subscription;

    public TextControllerSubscription(TextController controller, Job subscription) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        this.controller = controller;
        this.subscription = subscription;
    }
}
