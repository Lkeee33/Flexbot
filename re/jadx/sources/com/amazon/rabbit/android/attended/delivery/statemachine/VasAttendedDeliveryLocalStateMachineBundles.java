package com.amazon.rabbit.android.attended.delivery.statemachine;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.delivery.StandardDeliveryLocalStateMachineBundles;
import com.amazon.rabbit.android.onroad.getnextfulfillmentstatemachine.GetNextFulfillmentStateMachineInteractorKt;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: VasAttendedDeliveryLocalStateMachineBundles.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0002J0\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\r2\u0006\u0010\t\u001a\u00020\bH\u0002R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/attended/delivery/statemachine/VasAttendedDeliveryLocalStateMachineBundles;", "", "<init>", "()V", "VAS_ATTENDED_DELIVERY_LOCAL_SM_BUNDLES", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "getStateMachinePath", "", "name", "getAspectsFilePath", "getAspectFilesMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "RabbitAndroidAttendedDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VasAttendedDeliveryLocalStateMachineBundles {
    public static final VasAttendedDeliveryLocalStateMachineBundles INSTANCE;
    public static final List<LocalStateMachineBundle> VAS_ATTENDED_DELIVERY_LOCAL_SM_BUNDLES;

    static {
        VasAttendedDeliveryLocalStateMachineBundles vasAttendedDeliveryLocalStateMachineBundles = new VasAttendedDeliveryLocalStateMachineBundles();
        INSTANCE = vasAttendedDeliveryLocalStateMachineBundles;
        VAS_ATTENDED_DELIVERY_LOCAL_SM_BUNDLES = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle("OpenBoxDeliveryGuidance", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("OpenBoxDeliveryGuidance"), null, null, 12, null), new LocalStateMachineBundle(GetNextFulfillmentStateMachineInteractorKt.VAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME, vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath(GetNextFulfillmentStateMachineInteractorKt.VAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME), vasAttendedDeliveryLocalStateMachineBundles.getAspectsFilePath(GetNextFulfillmentStateMachineInteractorKt.VAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME), vasAttendedDeliveryLocalStateMachineBundles.getAspectFilesMap(GetNextFulfillmentStateMachineInteractorKt.VAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME)), new LocalStateMachineBundle("VasAttendedDeliveryReasonSelectionStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("VasAttendedDeliveryReasonSelectionStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectsFilePath("VasAttendedDeliveryReasonSelectionStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectFilesMap("VasAttendedDeliveryReasonSelectionStateMachine")), new LocalStateMachineBundle("VasAttendedDeliveryPostReasonSelectionStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("VasAttendedDeliveryPostReasonSelectionStateMachine"), null, null, 12, null), new LocalStateMachineBundle("RabbitItemVerificationStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("RabbitItemVerificationStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectsFilePath("RabbitItemVerificationStateMachine"), null, 8, null), new LocalStateMachineBundle("RabbitPhotoVerificationStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("RabbitPhotoVerificationStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectsFilePath("RabbitPhotoVerificationStateMachine"), null, 8, null), new LocalStateMachineBundle("RabbitPostPhotoVerificationStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("RabbitPostPhotoVerificationStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectsFilePath("RabbitPostPhotoVerificationStateMachine"), null, 8, null), new LocalStateMachineBundle("OTPShimStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("OTPShimStateMachine"), null, null, 12, null), new LocalStateMachineBundle("OTPWorkflowStateMachine", "statemachines/RabbitOTPStateMachine/OneTimePasswordWorkflowStateMachine.json", "statemachines/RabbitOTPStateMachine/OneTimePasswordWorkflowStateMachineAspects.json", null, 8, null), new LocalStateMachineBundle("RabbitItemVerificationShimStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("RabbitItemVerificationShimStateMachine"), null, null, 12, null), new LocalStateMachineBundle("TamperProofWorkflowStateMachine", vasAttendedDeliveryLocalStateMachineBundles.getStateMachinePath("TamperProofWorkflowStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectsFilePath("TamperProofWorkflowStateMachine"), vasAttendedDeliveryLocalStateMachineBundles.getAspectFilesMap("TamperProofWorkflowStateMachine"))});
    }

    private VasAttendedDeliveryLocalStateMachineBundles() {
    }

    private final HashMap<String, String> getAspectFilesMap(String name) {
        HashMap<String, String> map = new HashMap<>();
        map.put(StandardDeliveryLocalStateMachineBundles.QUERIES_FILE, name + "/queries.json");
        return map;
    }

    private final String getAspectsFilePath(String name) {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(name, "/aspects.json");
    }

    private final String getStateMachinePath(String name) {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(name, "/statemachine.json");
    }
}
