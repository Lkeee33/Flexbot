package com.amazon.rabbit.android.motivation.dagger;

import com.amazon.rabbit.android.motivation.data.LegacyTransporterMotivationStateMachineProvider;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineBroadcastReceiver;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineProvider;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationalContentHelper;
import com.amazon.rabbit.android.motivation.data.synchronizer.TransporterMotivationStateMachineDataSynchronizer;
import com.amazon.rabbit.android.motivation.download.imagecaching.CachedImageProvider;
import com.amazon.rabbit.android.motivation.download.imagecaching.ImageCachingTaskHandlerBuilder;
import com.amazon.rabbit.android.motivation.presentation.dynamiccontent.DynamicContentTaskHandlerBuilder;
import com.amazon.rabbit.android.motivation.presentation.dynamiccontent.imagecleanup.ImageCleanupTaskHandlerBuilder;
import com.amazon.rabbit.android.motivation.tasks.FetchItineraryIdentifierTask;
import com.amazon.rabbit.android.motivation.tasks.ValidateConditionsTaskHandlerBuilder;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: TransporterMotivationModule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/motivation/dagger/TransporterMotivationModule;", "", "<init>", "()V", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {DynamicContentTaskHandlerBuilder.class, TransporterMotivationStateMachineDataSynchronizer.class, LegacyTransporterMotivationStateMachineProvider.class, TransporterMotivationStateMachineProvider.class, TransporterMotivationStateMachineBroadcastReceiver.class, ImageCachingTaskHandlerBuilder.class, ImageCleanupTaskHandlerBuilder.class, TransporterMotivationalContentHelper.class, ValidateConditionsTaskHandlerBuilder.class, FetchItineraryIdentifierTask.class, CachedImageProvider.class}, library = true)
public final class TransporterMotivationModule {
}
