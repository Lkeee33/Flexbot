package com.amazon.ironhide.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes24.dex */
public final class RabbitIronhideHelperDaggerModule$$ModuleAdapter extends ModuleAdapter<RabbitIronhideHelperDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.ironhide.providerdetailsdocumenttasks.GetStoredProviderDetailsDocumentTaskHandlerBuilder", "members/com.amazon.ironhide.providerdetailsdocumenttasks.ValidateAndStoreProviderDetailsDocumentTaskHandlerBuilder", "members/com.amazon.ironhide.synchronizer.RabbitIronhideHelperSynchronizer", "members/com.amazon.ironhide.presentation.checkin.partner.helper.QRGeneratorBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public RabbitIronhideHelperDaggerModule$$ModuleAdapter() {
        super(RabbitIronhideHelperDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public RabbitIronhideHelperDaggerModule newModule() {
        return new RabbitIronhideHelperDaggerModule();
    }
}
