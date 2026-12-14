package com.amazon.rabbit.android.presentation.fullfunnel;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.platform.aspects.AspectHandler;
import com.amazon.rabbit.platform.aspects.AspectsInterpreter;
import com.amazon.rabbit.platform.aspects.IntegrationPointInput;
import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.Task;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerClientImpl;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.citibox.devices.domain.models.FinishedReason;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullFunnelTask.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001c\u0010\u0012\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/presentation/fullfunnel/FullFunnelTask;", "Lcom/amazon/rabbit/platform/tasks/Task;", "Lcom/amazon/rabbit/platform/aspects/AspectHandler;", "", "context", "Landroid/content/Context;", "transporterAttributeStore", "Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "fullFunnelDatastore", "Lcom/amazon/rabbit/android/presentation/fullfunnel/FullFunnelDatastore;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;Lcom/amazon/rabbit/android/presentation/fullfunnel/FullFunnelDatastore;)V", "metricDescription", "", "disconnectedEventName", "emptyReferrerCode", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "", AspectsInterpreter.INTEGRATION_POINT, "Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", "(Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "referrerClient", "Lcom/android/installreferrer/api/InstallReferrerClient;", "shouldSendReferrerInfo", "", "getAndSendReferrerInfo", "transporterId", "sendReferrerInfo", "referrerInfo", "Lcom/android/installreferrer/api/ReferrerDetails;", "sendFailureMetric", "referrerResponseCodeValue", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FullFunnelTask implements Task, AspectHandler<Object> {
    public static final int $stable = 8;
    private final Context context;
    private final String disconnectedEventName;
    private final String emptyReferrerCode;
    private final FullFunnelDatastore fullFunnelDatastore;
    private final String metricDescription;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    private final TransporterAttributeStore transporterAttributeStore;

    @Inject
    public FullFunnelTask(Context context, TransporterAttributeStore transporterAttributeStore, MobileAnalyticsHelper mobileAnalyticsHelper, FullFunnelDatastore fullFunnelDatastore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "transporterAttributeStore");
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        Intrinsics.checkNotNullParameter(fullFunnelDatastore, "fullFunnelDatastore");
        this.context = context;
        this.transporterAttributeStore = transporterAttributeStore;
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
        this.fullFunnelDatastore = fullFunnelDatastore;
        this.metricDescription = "referrer";
        this.disconnectedEventName = FinishedReason.DISCONNECTED;
        this.emptyReferrerCode = "EMPTY_REFERRER";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.amazon.rabbit.android.presentation.fullfunnel.FullFunnelTask$getAndSendReferrerInfo$1] */
    private final void getAndSendReferrerInfo(final String transporterId, final InstallReferrerClient referrerClient) {
        referrerClient.startConnection(new InstallReferrerStateListener() { // from class: com.amazon.rabbit.android.presentation.fullfunnel.FullFunnelTask.getAndSendReferrerInfo.1
            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerServiceDisconnected() {
                FullFunnelTask fullFunnelTask = FullFunnelTask.this;
                fullFunnelTask.sendFailureMetric(fullFunnelTask.disconnectedEventName);
                referrerClient.endConnection();
            }

            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerSetupFinished(int responseCode) {
                try {
                    if (responseCode != 0) {
                        FullFunnelTask.this.sendFailureMetric(String.valueOf(responseCode));
                        referrerClient.endConnection();
                        return;
                    }
                    FullFunnelTask fullFunnelTask = FullFunnelTask.this;
                    ReferrerDetails installReferrer = referrerClient.getInstallReferrer();
                    Intrinsics.checkNotNullExpressionValue(installReferrer, "getInstallReferrer(...)");
                    fullFunnelTask.sendReferrerInfo(installReferrer, FullFunnelTask.this.mobileAnalyticsHelper);
                    FullFunnelTask.this.fullFunnelDatastore.referrerInfoSent(transporterId);
                } catch (RemoteException e2) {
                    FullFunnelTask.this.sendFailureMetric(e2.toString());
                } finally {
                    referrerClient.endConnection();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendFailureMetric(String referrerResponseCodeValue) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_DOWNLOADED_CONTENT);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, this.metricDescription);
        rabbitMetric.addAttribute(EventAttributes.CODE, referrerResponseCodeValue);
        rabbitMetric.addFailureMetric();
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendReferrerInfo(ReferrerDetails referrerInfo, MobileAnalyticsHelper mobileAnalyticsHelper) {
        Bundle bundle = referrerInfo.mOriginalBundle;
        Bundle bundle2 = referrerInfo.mOriginalBundle;
        String string = bundle.getString("install_referrer");
        if (string == null || string.length() == 0) {
            sendFailureMetric(this.emptyReferrerCode);
            return;
        }
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_DOWNLOADED_CONTENT);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, this.metricDescription);
        rabbitMetric.addAttribute(EventAttributes.NETWORK_CALL_URL, string);
        rabbitMetric.addAttribute(EventAttributes.START_TIME, String.valueOf(bundle2.getLong("referrer_click_timestamp_seconds")));
        rabbitMetric.addAttribute(EventAttributes.STOP_TIME, String.valueOf(bundle2.getLong("install_begin_timestamp_seconds")));
        rabbitMetric.addAttribute(EventAttributes.TYPE, String.valueOf(bundle2.getBoolean("google_play_instant")));
        rabbitMetric.addAttribute(EventAttributes.STATE_MACHINE_VERSION, bundle2.getString("install_version"));
        rabbitMetric.addSuccessMetric();
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    private final boolean shouldSendReferrerInfo(FullFunnelDatastore fullFunnelDatastore, TransporterAttributeStore transporterAttributeStore) {
        return !fullFunnelDatastore.referrerInfoAlreadySent(transporterAttributeStore.getTransporterId());
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public JsonElement execute(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Context context = InstallReferrerClient.newBuilder(this.context).mContext;
        if (context == null) {
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
        InstallReferrerClientImpl installReferrerClientImpl = new InstallReferrerClientImpl(context);
        TransporterAttributeStore transporterAttributeStore = this.transporterAttributeStore;
        FullFunnelDatastore fullFunnelDatastore = this.fullFunnelDatastore;
        Intrinsics.checkNotNull(installReferrerClientImpl);
        run(transporterAttributeStore, fullFunnelDatastore, installReferrerClientImpl);
        return new JsonPrimitive(Boolean.TRUE);
    }

    @Override // com.amazon.rabbit.platform.aspects.ResultAspectHandler
    public Object execute(IntegrationPointInput<Object> integrationPointInput, Continuation<? super Unit> continuation) {
        Context context = InstallReferrerClient.newBuilder(this.context).mContext;
        if (context == null) {
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
        InstallReferrerClientImpl installReferrerClientImpl = new InstallReferrerClientImpl(context);
        TransporterAttributeStore transporterAttributeStore = this.transporterAttributeStore;
        FullFunnelDatastore fullFunnelDatastore = this.fullFunnelDatastore;
        Intrinsics.checkNotNull(installReferrerClientImpl);
        run(transporterAttributeStore, fullFunnelDatastore, installReferrerClientImpl);
        return Unit.INSTANCE;
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public /* bridge */ Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return super.execute(jsonElement, scope, continuation);
    }

    public final void run(TransporterAttributeStore transporterAttributeStore, FullFunnelDatastore fullFunnelDatastore, InstallReferrerClient referrerClient) {
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "transporterAttributeStore");
        Intrinsics.checkNotNullParameter(fullFunnelDatastore, "fullFunnelDatastore");
        Intrinsics.checkNotNullParameter(referrerClient, "referrerClient");
        if (shouldSendReferrerInfo(fullFunnelDatastore, transporterAttributeStore)) {
            String transporterId = transporterAttributeStore.getTransporterId();
            Intrinsics.checkNotNullExpressionValue(transporterId, "getTransporterId(...)");
            getAndSendReferrerInfo(transporterId, referrerClient);
        }
    }
}
