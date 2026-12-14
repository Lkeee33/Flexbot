package com.amazon.rabbit.returns.deeplinking;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.deeplink.handler.DeepLinkHandlerRegistry;
import com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar;
import com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazon.rabbit.returns.business.interfaces.NewsfeedDeeplinkTargetActivity;
import com.amazon.transportercommon.model.CompanyType;
import g.u0$$ExternalSyntheticLambda2;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsDeeplinkHandlerRegistrar.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/deeplinking/ReturnsDeeplinkHandlerRegistrar;", "Lcom/amazon/rabbit/android/deeplink/handler/HandlerRegistrar;", "<init>", "()V", "transporterAttributeStore", "Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "getTransporterAttributeStore", "()Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "setTransporterAttributeStore", "(Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;)V", "targetActivity", "Lcom/amazon/rabbit/returns/business/interfaces/NewsfeedDeeplinkTargetActivity;", "getTargetActivity", "()Lcom/amazon/rabbit/returns/business/interfaces/NewsfeedDeeplinkTargetActivity;", "setTargetActivity", "(Lcom/amazon/rabbit/returns/business/interfaces/NewsfeedDeeplinkTargetActivity;)V", "record", "", "handlerRegistry", "Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandlerRegistry;", "Companion", "ReturnsBuilder", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnsDeeplinkHandlerRegistrar implements HandlerRegistrar {
    public static final String SERVICE_AREA_KEY = "serviceareaid";

    @Inject
    public NewsfeedDeeplinkTargetActivity targetActivity;

    @Inject
    public TransporterAttributeStore transporterAttributeStore;

    /* JADX INFO: compiled from: ReturnsDeeplinkHandlerRegistrar.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/returns/deeplinking/ReturnsDeeplinkHandlerRegistrar$ReturnsBuilder;", "Lcom/amazon/rabbit/android/deeplink/input/ActivityInputBuilder;", "targetActivity", "Lcom/amazon/rabbit/returns/business/interfaces/NewsfeedDeeplinkTargetActivity;", "<init>", "(Lcom/amazon/rabbit/returns/business/interfaces/NewsfeedDeeplinkTargetActivity;)V", "getInput", "Landroid/content/Intent;", "params", "", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "context", "Landroid/content/Context;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnsBuilder implements ActivityInputBuilder {
        private final NewsfeedDeeplinkTargetActivity targetActivity;

        @Inject
        public ReturnsBuilder(NewsfeedDeeplinkTargetActivity targetActivity) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            this.targetActivity = targetActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
        public /* bridge */ Intent getInput(Map<String, String> map) {
            return (Intent) super.getInput(map);
        }

        @Override // com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
        public /* bridge */ Intent getInput(Map<String, String> map, Context context) {
            return super.getInput(map, context);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
        public Intent getInput(Map<String, String> params, String path) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            throw new UnsupportedOperationException();
        }

        @Override // com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
        public Intent getInput(Map<String, String> params, String path, Context context) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, this.targetActivity.getClass());
            String str = params.get(ReturnsDeeplinkHandlerRegistrar.SERVICE_AREA_KEY);
            if (str != null) {
                intent.putExtra(ReturnsDeeplinkHandlerRegistrar.SERVICE_AREA_KEY, str);
            }
            return intent;
        }

        @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
        public /* bridge */ /* synthetic */ Intent getInput(Map map) {
            return getInput((Map<String, String>) map);
        }

        @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
        public /* bridge */ /* synthetic */ Intent getInput(Map map, String str) {
            return getInput((Map<String, String>) map, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean record$lambda$0(ReturnsDeeplinkHandlerRegistrar returnsDeeplinkHandlerRegistrar) {
        return returnsDeeplinkHandlerRegistrar.getTransporterAttributeStore().getTransporterType() == CompanyType.CSP;
    }

    public final NewsfeedDeeplinkTargetActivity getTargetActivity() {
        NewsfeedDeeplinkTargetActivity newsfeedDeeplinkTargetActivity = this.targetActivity;
        if (newsfeedDeeplinkTargetActivity != null) {
            return newsfeedDeeplinkTargetActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("targetActivity");
        return null;
    }

    public final TransporterAttributeStore getTransporterAttributeStore() {
        TransporterAttributeStore transporterAttributeStore = this.transporterAttributeStore;
        if (transporterAttributeStore != null) {
            return transporterAttributeStore;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transporterAttributeStore");
        return null;
    }

    @Override // com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar
    public void record(DeepLinkHandlerRegistry handlerRegistry) {
        Intrinsics.checkNotNullParameter(handlerRegistry, "handlerRegistry");
        handlerRegistry.register(new ReturnsBuilder(getTargetActivity()), "/returnpackages", new u0$$ExternalSyntheticLambda2(this, 12));
    }

    public final void setTargetActivity(NewsfeedDeeplinkTargetActivity newsfeedDeeplinkTargetActivity) {
        Intrinsics.checkNotNullParameter(newsfeedDeeplinkTargetActivity, "<set-?>");
        this.targetActivity = newsfeedDeeplinkTargetActivity;
    }

    public final void setTransporterAttributeStore(TransporterAttributeStore transporterAttributeStore) {
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "<set-?>");
        this.transporterAttributeStore = transporterAttributeStore;
    }
}
