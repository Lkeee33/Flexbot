package com.withpersona.sdk2.inquiry.tracking.network;

import android.content.Context;
import com.withpersona.sdk2.inquiry.network.core.JsonAdapterBinding;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class TrackingEventsServiceModule {
    public static final Companion Companion = new Companion(0);
    public final Context context;
    public final String trackingEventsServiceServerEndpoint;

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/network/TrackingEventsServiceModule$Companion;", "", "<init>", "()V", "", "Lcom/withpersona/sdk2/inquiry/network/core/JsonAdapterBinding;", "provideMoshiJsonAdapterBinding", "()Ljava/util/Set;", "provideMoshiJsonAdapter", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Module
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Provides
        @JvmStatic
        @ElementsIntoSet
        public final Set<Object> provideMoshiJsonAdapter() {
            return SetsKt__SetsJVMKt.setOf(UiComponentError.Companion);
        }

        @Provides
        @JvmStatic
        @ElementsIntoSet
        public final Set<JsonAdapterBinding<?>> provideMoshiJsonAdapterBinding() {
            return SetsKt__SetsKt.emptySet();
        }
    }

    public TrackingEventsServiceModule(Context context, String str) {
        context.getClass();
        str.getClass();
        this.context = context;
        this.trackingEventsServiceServerEndpoint = str;
    }

    @Provides
    @JvmStatic
    @ElementsIntoSet
    public static final Set<Object> provideMoshiJsonAdapter() {
        return Companion.provideMoshiJsonAdapter();
    }

    @Provides
    @JvmStatic
    @ElementsIntoSet
    public static final Set<JsonAdapterBinding<?>> provideMoshiJsonAdapterBinding() {
        return Companion.provideMoshiJsonAdapterBinding();
    }

    @Provides
    public final Context provideContext() {
        return this.context;
    }

    @Provides
    @Singleton
    public final TrackingEventsServiceApi provideTrackingEventsServiceApi(Retrofit retrofit) {
        retrofit.getClass();
        Object objCreate = retrofit.create(TrackingEventsServiceApi.class);
        objCreate.getClass();
        return (TrackingEventsServiceApi) objCreate;
    }

    @Provides
    public final String serverEndpoint() {
        return this.trackingEventsServiceServerEndpoint;
    }
}
