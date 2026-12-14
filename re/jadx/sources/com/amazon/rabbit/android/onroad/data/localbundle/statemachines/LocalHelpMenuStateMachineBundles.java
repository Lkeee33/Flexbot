package com.amazon.rabbit.android.onroad.data.localbundle.statemachines;

import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: LocalHelpMenuStateMachineBundles.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/LocalHelpMenuStateMachineBundles;", "Lcom/amazon/rabbit/android/onroad/data/localbundle/statemachines/BaseLocalStopExecutionStateMachineBundle;", "<init>", "()V", "getLocalStateMachineBundles", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "markExceptionStateMachines", "returnPackageStateMachines", "unableToDeliverStateMachines", "Companion", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalHelpMenuStateMachineBundles extends BaseLocalStopExecutionStateMachineBundle {
    public static final String CALL_CUSTOMER_SM = "RabbitCallCustomerStateMachine";
    public static final String CALL_SUPPORT_SM = "RabbitCallSupportStateMachine";
    public static final String CALL_SUPPORT_SM_V2 = "RabbitCallSupportStateMachineV2";
    public static final String DOG_HAZARD_FEEDBACK_SM = "RabbitDogHazardFeedbackStateMachine";
    public static final String MANUAL_ENTRY_SM = "RabbitManualEntryStateMachine";
    public static final String MARK_EXCEPTION_SM = "RabbitMarkExceptionStateMachine";
    public static final String MARK_EXCEPTION_SM_V2 = "RabbitMarkExceptionStateMachineV2";
    public static final String MARK_EXCEPTION_SM_V3 = "RabbitMarkExceptionStateMachineV3";
    public static final String MARK_EXCEPTION_SM_V4 = "RabbitMarkExceptionStateMachineV4";
    public static final String PROPAGATE_VALUE_SM = "RabbitPropagateValueStateMachine";
    public static final String RETURN_PACKAGES_SM = "RabbitReturnPackagesStateMachine";
    public static final String RETURN_PACKAGES_SM_V2 = "RabbitReturnPackagesStateMachineV2";
    public static final String RETURN_PACKAGES_SM_V3 = "RabbitReturnPackagesStateMachineV3";
    public static final String RETURN_PACKAGES_SM_V4 = "RabbitReturnPackagesStateMachineV4";
    public static final String SELECT_GPS_NOT_WORKING_SM = "RabbitSelectGpsNotWorkingStateMachine";
    public static final String TEXT_CUSTOMER_SM = "RabbitTextCustomerStateMachine";
    public static final String UNABLE_TO_DELIVER_COMPLETION_SM = "RabbitUnableToDeliverCompletionStateMachine";
    public static final String UNABLE_TO_DELIVER_READ_FULFILLMENTS_SM = "RabbitUnableToDeliverReadFulfillmentsStateMachine";
    public static final String UNABLE_TO_DELIVER_UPSERT_FULFILLMENTS_SM = "RabbitUnableToDeliverUpsertFulfillmentsStateMachine";
    public static final String UNSCAN_PACKAGES_SM = "RabbitUnscanPackagesStateMachine";
    private final List<LocalStateMachineBundle> markExceptionStateMachines = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(MARK_EXCEPTION_SM, getStateMachinePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM), getAspectsFilePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM), null, 8, null), new LocalStateMachineBundle(MARK_EXCEPTION_SM_V2, getStateMachinePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM_V2), getAspectsFilePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM_V2), null, 8, null), new LocalStateMachineBundle(MARK_EXCEPTION_SM_V3, getStateMachinePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM_V3), getAspectsFilePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM_V3), null, 8, null), new LocalStateMachineBundle(MARK_EXCEPTION_SM_V4, getStateMachinePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM_V4), getAspectsFilePath$RabbitAndroidOnRoad_release(MARK_EXCEPTION_SM_V4), null, 8, null)});
    private final List<LocalStateMachineBundle> returnPackageStateMachines = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle(RETURN_PACKAGES_SM, getStateMachinePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM), getAspectsFilePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM), null, 8, null), new LocalStateMachineBundle(RETURN_PACKAGES_SM_V2, getStateMachinePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V2), getAspectsFilePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V2), null, 8, null), new LocalStateMachineBundle(RETURN_PACKAGES_SM_V3, getStateMachinePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V3), getAspectsFilePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V3), null, 8, null), new LocalStateMachineBundle(RETURN_PACKAGES_SM_V4, getStateMachinePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V4), getAspectsFilePath$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V4), getAspectFilesMap$RabbitAndroidOnRoad_release(RETURN_PACKAGES_SM_V4))});
    private final List<LocalStateMachineBundle> unableToDeliverStateMachines = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle("RabbitUnableToDeliverReadFulfillmentsStateMachine", getStateMachinePath$RabbitAndroidOnRoad_release("RabbitUnableToDeliverReadFulfillmentsStateMachine"), null, getAspectFilesMap$RabbitAndroidOnRoad_release("RabbitUnableToDeliverReadFulfillmentsStateMachine"), 4, null), new LocalStateMachineBundle("RabbitUnableToDeliverUpsertFulfillmentsStateMachine", getStateMachinePath$RabbitAndroidOnRoad_release("RabbitUnableToDeliverUpsertFulfillmentsStateMachine"), null, null, 12, null), new LocalStateMachineBundle("RabbitUnableToDeliverCompletionStateMachine", getStateMachinePath$RabbitAndroidOnRoad_release("RabbitUnableToDeliverCompletionStateMachine"), null, null, 12, null)});

    @Inject
    public LocalHelpMenuStateMachineBundles() {
    }

    @Override // com.amazon.rabbit.android.onroad.data.localbundle.statemachines.BaseLocalStopExecutionStateMachineBundle
    public List<LocalStateMachineBundle> getLocalStateMachineBundles() {
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle("RabbitCallCustomerStateMachine", getStateMachinePath$RabbitAndroidOnRoad_release("RabbitCallCustomerStateMachine"), getAspectsFilePath$RabbitAndroidOnRoad_release("RabbitCallCustomerStateMachine"), null, 8, null), new LocalStateMachineBundle(CALL_SUPPORT_SM, getStateMachinePath$RabbitAndroidOnRoad_release(CALL_SUPPORT_SM), getAspectsFilePath$RabbitAndroidOnRoad_release(CALL_SUPPORT_SM), null, 8, null), new LocalStateMachineBundle("RabbitCallSupportStateMachineV2", getStateMachinePath$RabbitAndroidOnRoad_release("RabbitCallSupportStateMachineV2"), getAspectsFilePath$RabbitAndroidOnRoad_release("RabbitCallSupportStateMachineV2"), null, 8, null), new LocalStateMachineBundle(DOG_HAZARD_FEEDBACK_SM, getStateMachinePath$RabbitAndroidOnRoad_release(DOG_HAZARD_FEEDBACK_SM), getAspectsFilePath$RabbitAndroidOnRoad_release(DOG_HAZARD_FEEDBACK_SM), null, 8, null), new LocalStateMachineBundle(MANUAL_ENTRY_SM, getStateMachinePath$RabbitAndroidOnRoad_release(MANUAL_ENTRY_SM), getAspectsFilePath$RabbitAndroidOnRoad_release(MANUAL_ENTRY_SM), null, 8, null), new LocalStateMachineBundle(PROPAGATE_VALUE_SM, getStateMachinePath$RabbitAndroidOnRoad_release(PROPAGATE_VALUE_SM), null, null, 12, null), new LocalStateMachineBundle(SELECT_GPS_NOT_WORKING_SM, getStateMachinePath$RabbitAndroidOnRoad_release(SELECT_GPS_NOT_WORKING_SM), null, null, 12, null), new LocalStateMachineBundle("RabbitTextCustomerStateMachine", getStateMachinePath$RabbitAndroidOnRoad_release("RabbitTextCustomerStateMachine"), getAspectsFilePath$RabbitAndroidOnRoad_release("RabbitTextCustomerStateMachine"), null, 8, null), new LocalStateMachineBundle(UNSCAN_PACKAGES_SM, getStateMachinePath$RabbitAndroidOnRoad_release(UNSCAN_PACKAGES_SM), getAspectsFilePath$RabbitAndroidOnRoad_release(UNSCAN_PACKAGES_SM), null, 8, null)}), (Iterable) this.returnPackageStateMachines), (Iterable) this.markExceptionStateMachines), (Iterable) this.unableToDeliverStateMachines);
    }
}
