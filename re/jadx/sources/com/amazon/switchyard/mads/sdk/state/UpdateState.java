package com.amazon.switchyard.mads.sdk.state;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.amazon.switchyard.mads.sdk.state.UpdateState, still in use, count: 1, list:
  (r4v2 com.amazon.switchyard.mads.sdk.state.UpdateState) from 0x0062: IPUT 
  (wrap java.util.List<com.amazon.switchyard.mads.sdk.state.UpdateState>:0x005e: INVOKE 
  (wrap com.amazon.switchyard.mads.sdk.state.UpdateState[]:0x005a: FILLED_NEW_ARRAY 
  (r0v0 com.amazon.switchyard.mads.sdk.state.UpdateState)
  (r2v2 com.amazon.switchyard.mads.sdk.state.UpdateState)
  (r3v2 com.amazon.switchyard.mads.sdk.state.UpdateState)
 A[WRAPPED] elemType: com.amazon.switchyard.mads.sdk.state.UpdateState)
 STATIC call: java.util.Arrays.asList(java.lang.Object[]):java.util.List A[MD:<T>:(T[]):java.util.List<T> VARARG (c), VARARG_CALL, WRAPPED])
  (r4v2 com.amazon.switchyard.mads.sdk.state.UpdateState)
 com.amazon.switchyard.mads.sdk.state.UpdateState.canTransitionFrom java.util.List
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes18.dex */
public final class UpdateState {
    CHECK_FOR_UPDATE,
    UPDATE_REQUIRED,
    DOWNLOADING,
    READY_FOR_INSTALL,
    SUPPORTED_VERSION;

    private List<UpdateState> canTransitionFrom;

    static {
        UpdateState updateState = CHECK_FOR_UPDATE;
        UpdateState updateState2 = UPDATE_REQUIRED;
        UpdateState updateState3 = DOWNLOADING;
        UpdateState updateState4 = READY_FOR_INSTALL;
        updateState.canTransitionFrom = Collections.EMPTY_LIST;
        updateState2.canTransitionFrom = Arrays.asList(updateState, updateState3);
        updateState3.canTransitionFrom = Arrays.asList(updateState2, updateState4);
        updateState4.canTransitionFrom = Arrays.asList(updateState3);
        updateState.canTransitionFrom = Arrays.asList(updateState, updateState3, updateState4);
    }

    private UpdateState() {
        super(str, i);
    }

    public static UpdateState valueOf(String str) {
        return (UpdateState) Enum.valueOf(UpdateState.class, str);
    }

    public static UpdateState[] values() {
        return (UpdateState[]) $VALUES.clone();
    }

    public List<UpdateState> getCanTransitionFrom() {
        return this.canTransitionFrom;
    }
}
