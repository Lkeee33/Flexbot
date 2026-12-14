package com.amazon.rabbit.android.presentation.checkin;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class CheckInWorkFlowController$$InjectAdapter extends Binding<CheckInWorkFlowController> implements Provider<CheckInWorkFlowController> {
    public CheckInWorkFlowController$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.checkin.CheckInWorkFlowController", "members/com.amazon.rabbit.android.presentation.checkin.CheckInWorkFlowController", false, CheckInWorkFlowController.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CheckInWorkFlowController get() {
        return new CheckInWorkFlowController();
    }
}
