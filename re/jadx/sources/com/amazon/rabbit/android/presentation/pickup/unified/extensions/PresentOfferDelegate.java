package com.amazon.rabbit.android.presentation.pickup.unified.extensions;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.work.impl.model.Preference$$ExternalSyntheticOutline0;
import com.amazon.lastmile.rabbit.routeassignment.RouteAssignmentOrchestrator;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.unifiedautoassign.presentoffer.OfferDetailsResult;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentOfferDelegate.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001d\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fH\u0002¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/unified/extensions/PresentOfferDelegate;", "Lcom/amazon/rabbit/android/presentation/pickup/unified/extensions/ModelToStateMachineDelegate;", "Lcom/amazon/lastmile/rabbit/routeassignment/RouteAssignmentOrchestrator$Model$PresentOfferDetails;", "model", "<init>", "(Lcom/amazon/lastmile/rabbit/routeassignment/RouteAssignmentOrchestrator$Model$PresentOfferDetails;)V", HistoryManagerImpl.INPUT_KEY, "", "resultEvent", "Lcom/amazon/lastmile/rabbit/routeassignment/RouteAssignmentOrchestrator$Event;", "result", "Lkotlin/Result;", "Lcom/google/gson/JsonElement;", "(Ljava/lang/Object;)Lcom/amazon/lastmile/rabbit/routeassignment/RouteAssignmentOrchestrator$Event;", "parseResult", "Lcom/amazon/rabbit/unifiedautoassign/presentoffer/OfferDetailsResult;", "getEvent", "status", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PresentOfferDelegate extends ModelToStateMachineDelegate<RouteAssignmentOrchestrator.Model.PresentOfferDetails> {
    public static final String PRESENT_OFFER_SM = "AutoAssignPresentOfferStateMachine";
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PresentOfferDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferDetailsResult.values().length];
            try {
                iArr[OfferDetailsResult.ACCEPTED_OFFER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PresentOfferDelegate(RouteAssignmentOrchestrator.Model.PresentOfferDetails model) {
        super(model, PRESENT_OFFER_SM);
        Intrinsics.checkNotNullParameter(model, "model");
    }

    private final RouteAssignmentOrchestrator.Event getEvent(JsonElement status) {
        return WhenMappings.$EnumSwitchMapping$0[parseResult(status).ordinal()] == 1 ? RouteAssignmentOrchestrator.Event.RouteOfferAcknowledged.INSTANCE : RouteAssignmentOrchestrator.Event.RouteOfferExpired.INSTANCE;
    }

    private final OfferDetailsResult parseResult(JsonElement result) {
        try {
            String asString = result.getAsJsonObject().get("status").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return OfferDetailsResult.valueOf(asString);
        } catch (IllegalArgumentException e2) {
            Preference$$ExternalSyntheticOutline0.m("Failure while attempting to parse result from PresentOfferDetails. ", e2.getMessage(), "PresentOfferDelegate", null);
            return OfferDetailsResult.EXCEPTION;
        }
    }

    @Override // com.amazon.rabbit.android.presentation.pickup.unified.extensions.ModelToStateMachineDelegate
    public Object input(RouteAssignmentOrchestrator.Model.PresentOfferDetails model) {
        Intrinsics.checkNotNullParameter(model, "model");
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(JsonObject.class, model.getOffer().getJsonObject().toString());
        Intrinsics.checkNotNull(jsonObject);
        return jsonObject;
    }

    @Override // com.amazon.rabbit.android.presentation.pickup.unified.extensions.ModelToStateMachineDelegate
    public RouteAssignmentOrchestrator.Event resultEvent(Object result) {
        return Result.m21541exceptionOrNullimpl(result) == null ? getEvent((JsonElement) result) : RouteAssignmentOrchestrator.Event.RouteOfferExpired.INSTANCE;
    }
}
