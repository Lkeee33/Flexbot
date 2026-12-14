package com.amazon.rabbit.onroad.workflow;

import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.lastmile.mobile.workflow.migration.JsonArrayBuilder;
import com.amazon.lastmile.mobile.workflow.migration.JsonElementKt;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.lastmile.mobile.workflow.migration.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StopExecutionWorkflowV6Enhanced.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonObjectBuilder;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2", f = "StopExecutionWorkflowV6Enhanced.kt", i = {0}, l = {336}, m = "invokeSuspend", n = {"$this$objAsync"}, nl = {335}, s = {"L$0"}, v = 2)
public final class StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2 extends SuspendLambda implements Function2<JsonObjectBuilder, Continuation<? super Unit>, Object> {
    final /* synthetic */ State.Context $context;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StopExecutionWorkflowV6Enhanced.PrepareToSetNotStartedFulfillmentsToInProgress this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2(State.Context context, StopExecutionWorkflowV6Enhanced.PrepareToSetNotStartedFulfillmentsToInProgress prepareToSetNotStartedFulfillmentsToInProgress, Continuation<? super StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = prepareToSetNotStartedFulfillmentsToInProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(JsonArrayBuilder jsonArrayBuilder) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(JsonArrayBuilder jsonArrayBuilder) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(JsonObjectBuilder jsonObjectBuilder) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(JsonArrayBuilder jsonArrayBuilder) {
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2 stopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2 = new StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2(this.$context, this.this$0, continuation);
        stopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2.L$0 = obj;
        return stopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(JsonObjectBuilder jsonObjectBuilder, Continuation<? super Unit> continuation) {
        return ((StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2) create(jsonObjectBuilder, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JsonObjectBuilder jsonObjectBuilder;
        String str;
        JsonObjectBuilder jsonObjectBuilder2 = (JsonObjectBuilder) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            State.Context context = this.$context;
            Object input = this.this$0.getInput();
            this.L$0 = jsonObjectBuilder2;
            this.L$1 = jsonObjectBuilder2;
            this.L$2 = "fulfillments";
            this.label = 1;
            obj = context.getParameterValue("Rabbit.Task('rabbit:onroad:FilterFlatModelObjectsIntrinsic', $.filterInput)", input, (Continuation<Object>) this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonObjectBuilder = jsonObjectBuilder2;
            str = "fulfillments";
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$2;
            jsonObjectBuilder = (JsonObjectBuilder) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        jsonObjectBuilder.to(str, obj);
        jsonObjectBuilder2.to(MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, JsonElementKt.array(new StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2$$ExternalSyntheticLambda0()));
        jsonObjectBuilder2.to("workflowConstructs", JsonElementKt.array(new StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2$$ExternalSyntheticLambda1()));
        jsonObjectBuilder2.to("dependencyStatusReasonMap", JsonElementKt.obj(new StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2$$ExternalSyntheticLambda2()));
        jsonObjectBuilder2.to("containers", JsonElementKt.array(new StopExecutionWorkflowV6Enhanced$PrepareToSetNotStartedFulfillmentsToInProgress$before$2$$ExternalSyntheticLambda3()));
        return Unit.INSTANCE;
    }
}
