package com.amazon.rabbit.android.motivation.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes28.dex */
public final class TransporterMotivationModule$$ModuleAdapter extends ModuleAdapter<TransporterMotivationModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.motivation.presentation.dynamiccontent.DynamicContentTaskHandlerBuilder", "members/com.amazon.rabbit.android.motivation.data.synchronizer.TransporterMotivationStateMachineDataSynchronizer", "members/com.amazon.rabbit.android.motivation.data.LegacyTransporterMotivationStateMachineProvider", "members/com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineProvider", "members/com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineBroadcastReceiver", "members/com.amazon.rabbit.android.motivation.download.imagecaching.ImageCachingTaskHandlerBuilder", "members/com.amazon.rabbit.android.motivation.presentation.dynamiccontent.imagecleanup.ImageCleanupTaskHandlerBuilder", "members/com.amazon.rabbit.android.motivation.data.TransporterMotivationalContentHelper", "members/com.amazon.rabbit.android.motivation.tasks.ValidateConditionsTaskHandlerBuilder", "members/com.amazon.rabbit.android.motivation.tasks.FetchItineraryIdentifierTask", "members/com.amazon.rabbit.android.motivation.download.imagecaching.CachedImageProvider"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public TransporterMotivationModule$$ModuleAdapter() {
        super(TransporterMotivationModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public TransporterMotivationModule newModule() {
        return new TransporterMotivationModule();
    }
}
