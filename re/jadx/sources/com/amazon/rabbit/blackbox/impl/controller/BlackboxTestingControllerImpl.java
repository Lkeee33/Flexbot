package com.amazon.rabbit.blackbox.impl.controller;

import android.content.Context;
import com.amazon.rabbit.blackbox.BlackboxTestingController;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlackboxTestingControllerImpl.kt */
/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/blackbox/impl/controller/BlackboxTestingControllerImpl;", "Lcom/amazon/rabbit/blackbox/BlackboxTestingController;", "<init>", "()V", "enable", "", "context", "Landroid/content/Context;", "itineraryJson", "", "options", "Lcom/amazon/rabbit/blackbox/BlackboxTestingController$EnableOptions;", "disable", "Lcom/amazon/rabbit/blackbox/BlackboxTestingController$DisableOptions;", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlackboxTestingControllerImpl implements BlackboxTestingController {
    @Inject
    public BlackboxTestingControllerImpl() {
    }

    @Override // com.amazon.rabbit.blackbox.BlackboxTestingController
    public boolean disable(Context context, BlackboxTestingController.DisableOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        return false;
    }

    @Override // com.amazon.rabbit.blackbox.BlackboxTestingController
    public boolean enable(Context context, String itineraryJson, BlackboxTestingController.EnableOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryJson, "itineraryJson");
        Intrinsics.checkNotNullParameter(options, "options");
        return false;
    }
}
