package com.amazon.rabbit.routeassignment.business.helpers;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class RouteAssignmentMessageCreator$$InjectAdapter extends Binding<RouteAssignmentMessageCreator> implements Provider<RouteAssignmentMessageCreator> {
    public RouteAssignmentMessageCreator$$InjectAdapter() {
        super("com.amazon.rabbit.routeassignment.business.helpers.RouteAssignmentMessageCreator", "members/com.amazon.rabbit.routeassignment.business.helpers.RouteAssignmentMessageCreator", true, RouteAssignmentMessageCreator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteAssignmentMessageCreator get() {
        return new RouteAssignmentMessageCreator();
    }
}
