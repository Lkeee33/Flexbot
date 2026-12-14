package com.amazon.flex.scheduling.reservations.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes24.dex */
public final class FlexSchedulingReservationsModule$$ModuleAdapter extends ModuleAdapter<FlexSchedulingReservationsModule> {
    private static final String[] INJECTS = {"members/com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsFragment"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public FlexSchedulingReservationsModule$$ModuleAdapter() {
        super(FlexSchedulingReservationsModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public FlexSchedulingReservationsModule newModule() {
        return new FlexSchedulingReservationsModule();
    }
}
