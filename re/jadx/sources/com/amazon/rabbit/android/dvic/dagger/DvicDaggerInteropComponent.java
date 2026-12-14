package com.amazon.rabbit.android.dvic.dagger;

import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.dvic.business.SessionProvider;
import com.amazon.rabbit.android.dvic.util.FirstTimeDialogStore;
import com.amazon.rabbit.android.dvic.util.NetworkStateProvider;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.Module;
import dagger.ObjectGraph;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DvicDaggerInteropComponent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u001e\u0010\f\u001a\u0002H\r\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u0001*\u00020\u0005H\u0082\b¢\u0006\u0002\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/dagger/DvicDaggerInteropComponent;", "", "provideFirstTimeDialogStore", "Lcom/amazon/rabbit/android/dvic/util/FirstTimeDialogStore;", "objectGraph", "Ldagger/ObjectGraph;", "sessionProvider", "Lcom/amazon/rabbit/android/dvic/business/SessionProvider;", "networkStateProvider", "Lcom/amazon/rabbit/android/dvic/util/NetworkStateProvider;", "provideIRabbitEventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "get", ExifInterface.GPS_DIRECTION_TRUE, "(Ldagger/ObjectGraph;)Ljava/lang/Object;", "DaggerModule", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DvicDaggerInteropComponent {

    /* JADX INFO: compiled from: DvicDaggerInteropComponent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/dagger/DvicDaggerInteropComponent$DaggerModule;", "", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Module(complete = false, injects = {FirstTimeDialogStore.class, SessionProvider.class, NetworkStateProvider.class, MobileAnalyticsHelper.class}, library = true)
    public static final class DaggerModule {
        public static final int $stable = 0;
    }

    /* JADX INFO: compiled from: DvicDaggerInteropComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static NetworkStateProvider networkStateProvider(DvicDaggerInteropComponent dvicDaggerInteropComponent, ObjectGraph objectGraph) {
            Intrinsics.checkNotNullParameter(objectGraph, "objectGraph");
            return DvicDaggerInteropComponent.super.networkStateProvider(objectGraph);
        }

        @Deprecated
        public static FirstTimeDialogStore provideFirstTimeDialogStore(DvicDaggerInteropComponent dvicDaggerInteropComponent, ObjectGraph objectGraph) {
            Intrinsics.checkNotNullParameter(objectGraph, "objectGraph");
            return DvicDaggerInteropComponent.super.provideFirstTimeDialogStore(objectGraph);
        }

        @Deprecated
        public static IRabbitEventClient provideIRabbitEventClient(DvicDaggerInteropComponent dvicDaggerInteropComponent, ObjectGraph objectGraph) {
            Intrinsics.checkNotNullParameter(objectGraph, "objectGraph");
            return DvicDaggerInteropComponent.super.provideIRabbitEventClient(objectGraph);
        }

        @Deprecated
        public static SessionProvider sessionProvider(DvicDaggerInteropComponent dvicDaggerInteropComponent, ObjectGraph objectGraph) {
            Intrinsics.checkNotNullParameter(objectGraph, "objectGraph");
            return DvicDaggerInteropComponent.super.sessionProvider(objectGraph);
        }
    }

    private /* synthetic */ default <T> T get(ObjectGraph objectGraph) {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        T t2 = (T) objectGraph.get(Object.class);
        Intrinsics.checkNotNullExpressionValue(t2, "get(...)");
        return t2;
    }

    default NetworkStateProvider networkStateProvider(ObjectGraph objectGraph) {
        return (NetworkStateProvider) ArraySet$$ExternalSyntheticOutline0.m(objectGraph, "objectGraph", NetworkStateProvider.class, "get(...)");
    }

    default FirstTimeDialogStore provideFirstTimeDialogStore(ObjectGraph objectGraph) {
        return (FirstTimeDialogStore) ArraySet$$ExternalSyntheticOutline0.m(objectGraph, "objectGraph", FirstTimeDialogStore.class, "get(...)");
    }

    default IRabbitEventClient provideIRabbitEventClient(ObjectGraph objectGraph) {
        return (IRabbitEventClient) ArraySet$$ExternalSyntheticOutline0.m(objectGraph, "objectGraph", MobileAnalyticsHelper.class, "get(...)");
    }

    default SessionProvider sessionProvider(ObjectGraph objectGraph) {
        return (SessionProvider) ArraySet$$ExternalSyntheticOutline0.m(objectGraph, "objectGraph", SessionProvider.class, "get(...)");
    }
}
