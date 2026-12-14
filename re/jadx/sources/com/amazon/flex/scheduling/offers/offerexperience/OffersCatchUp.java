package com.amazon.flex.scheduling.offers.offerexperience;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offers.offerlist.external.ActivityToRouterCommunication;
import com.amazon.rabbit.brics.Router;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersCatchUp.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OffersCatchUp;", "", "isBuilt", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "value", "isStale", "()Z", "markStale", "", "appeared", "router", "Lcom/amazon/rabbit/brics/Router;", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OffersCatchUp {
    private static final String TAG;
    private final Function0<Boolean> isBuilt;
    private boolean isStale;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OffersCatchUp.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OffersCatchUp$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return OffersCatchUp.TAG;
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("OffersCatchUp", "getSimpleName(...)");
        TAG = "OffersCatchUp";
    }

    public OffersCatchUp(Function0<Boolean> isBuilt) {
        Intrinsics.checkNotNullParameter(isBuilt, "isBuilt");
        this.isBuilt = isBuilt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void appeared(Router<?> router) {
        Intrinsics.checkNotNullParameter(router, "router");
        if (this.isStale) {
            this.isStale = false;
            AesGcmProtoSerialization$$ExternalSyntheticLambda1.m(TAG, ": an action from Today left the Offers list stale, so it refetches as it appears", "OffersCatchUp", (Throwable) null);
            ActivityToRouterCommunication activityToRouterCommunication = router instanceof ActivityToRouterCommunication ? (ActivityToRouterCommunication) router : null;
            if (activityToRouterCommunication != null) {
                activityToRouterCommunication.onFilterDetailsActivityResult(true);
            }
        }
    }

    /* JADX INFO: renamed from: isStale, reason: from getter */
    public final boolean getIsStale() {
        return this.isStale;
    }

    public final void markStale() {
        if (this.isBuilt.invoke().booleanValue()) {
            this.isStale = true;
        }
    }
}
