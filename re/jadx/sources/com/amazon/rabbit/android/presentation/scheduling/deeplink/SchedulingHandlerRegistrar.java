package com.amazon.rabbit.android.presentation.scheduling.deeplink;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.deeplink.handler.DeepLinkHandlerRegistry;
import com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt$$ExternalSyntheticLambda50;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingHandlerRegistrar.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scheduling/deeplink/SchedulingHandlerRegistrar;", "Lcom/amazon/rabbit/android/deeplink/handler/HandlerRegistrar;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "record", "", "handlerRegistry", "Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandlerRegistry;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingHandlerRegistrar implements HandlerRegistrar {
    public static final String ASSIGNMENT_ID_KEY = "assignmentId";
    public static final String BLOCK_DATE_KEY = "blockDate";
    public static final String FORFEIT_BLOCK_PATH = "/forfeitblock";
    public static final String SERVICE_KEY = "SERVICE";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    public static final int $stable = 8;

    @Inject
    public SchedulingHandlerRegistrar(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean record$lambda$0() {
        return true;
    }

    @Override // com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar
    public void record(DeepLinkHandlerRegistry handlerRegistry) {
        Intrinsics.checkNotNullParameter(handlerRegistry, "handlerRegistry");
        handlerRegistry.register(new ForfeitBlockInputBuilder(this.mobileAnalyticsHelper), FORFEIT_BLOCK_PATH, new String0_commonMainKt$$ExternalSyntheticLambda50(4));
    }
}
