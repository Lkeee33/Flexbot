package com.amazon.rabbit.android.guidance;

import com.amazon.rabbit.naviguidance.NaviGuidanceController;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DriverGuidanceError.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/guidance/DriverGuidanceError;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "COULD_NOT_LOAD_STATE_MACHINE", "STATE_MACHINE_EXECUTION_FAILED", "STATE_MACHINE_INPUT_INVALID", "STATE_MACHINE_NAME_INVALID", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DriverGuidanceError {
    COULD_NOT_LOAD_STATE_MACHINE("could_not_load_stateMachine"),
    STATE_MACHINE_EXECUTION_FAILED(NaviGuidanceController.LEGACY_ERRORTYPE_STATEMACHINE_EXECUTION_FAILED),
    STATE_MACHINE_INPUT_INVALID("statemachine_input_invalid"),
    STATE_MACHINE_NAME_INVALID("statemachine_name_invalid");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    DriverGuidanceError(String str) {
        this.value = str;
    }

    public static EnumEntries<DriverGuidanceError> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
