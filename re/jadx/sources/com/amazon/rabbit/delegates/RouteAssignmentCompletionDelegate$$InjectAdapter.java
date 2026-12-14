package com.amazon.rabbit.delegates;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class RouteAssignmentCompletionDelegate$$InjectAdapter extends Binding<RouteAssignmentCompletionDelegate> implements Provider<RouteAssignmentCompletionDelegate> {
    public RouteAssignmentCompletionDelegate$$InjectAdapter() {
        super("com.amazon.rabbit.delegates.RouteAssignmentCompletionDelegate", "members/com.amazon.rabbit.delegates.RouteAssignmentCompletionDelegate", false, RouteAssignmentCompletionDelegate.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteAssignmentCompletionDelegate get() {
        return new RouteAssignmentCompletionDelegate();
    }
}
