package com.amazon.rabbit.android.attended.delivery.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes27.dex */
public final class VasAttendedDeliveryDaggerModule$$ModuleAdapter extends ModuleAdapter<VasAttendedDeliveryDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.attended.delivery.getfeatureflags.GetFeatureFlagsTask", "members/com.amazon.rabbit.android.attended.delivery.fulfillmenttypedatahandler.VasAttendedDeliveryFulfillmentDataHandler"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public VasAttendedDeliveryDaggerModule$$ModuleAdapter() {
        super(VasAttendedDeliveryDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public VasAttendedDeliveryDaggerModule newModule() {
        return new VasAttendedDeliveryDaggerModule();
    }
}
