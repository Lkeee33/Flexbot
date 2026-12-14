package com.amazon.rabbit.android;

import com.amazon.jjcomms.transport.HeartbeatManagerImpl;
import com.amazon.jjcomms.transport.HeartbeatManagerImpl$$ExternalSyntheticLambda0;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class RabbitANRHandler$$ExternalSyntheticLambda7 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ RabbitANRHandler$$ExternalSyntheticLambda7(Function1 function1, int i2) {
        this.$r8$classId = i2;
        this.f$0 = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i2) {
            case 0:
                return RabbitANRHandler.shouldSuppressFrame$lambda$1((RabbitANRHandler$$ExternalSyntheticLambda6) function1, obj);
            default:
                return HeartbeatManagerImpl.handlePong$lambda$1((HeartbeatManagerImpl$$ExternalSyntheticLambda0) function1, obj);
        }
    }
}
