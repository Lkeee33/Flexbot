package com.amazon.driversafety.safetyenforcement.enforcement;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DriverSafetyEnforcementStorageDelegate.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementStorageDelegate;", "", "store", "", "enforcement", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "(Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enforcementsForWindow", "", "from", "", TypedValues.TransitionType.S_TO, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearStorage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyEnforcementStorageDelegate {
    Object clearStorage(Continuation<? super Unit> continuation);

    Object enforcementsForWindow(long j2, long j3, Continuation<? super List<DriverSafetyEnforcement>> continuation);

    Object store(DriverSafetyEnforcement driverSafetyEnforcement, Continuation<? super Unit> continuation);
}
