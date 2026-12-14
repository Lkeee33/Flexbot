package com.amazon.rabbit.returns.business.revy.metrics;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class RevyAdolWorkflowSession$$InjectAdapter extends Binding<RevyAdolWorkflowSession> implements Provider<RevyAdolWorkflowSession> {
    public RevyAdolWorkflowSession$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.revy.metrics.RevyAdolWorkflowSession", "members/com.amazon.rabbit.returns.business.revy.metrics.RevyAdolWorkflowSession", true, RevyAdolWorkflowSession.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RevyAdolWorkflowSession get() {
        return new RevyAdolWorkflowSession();
    }
}
