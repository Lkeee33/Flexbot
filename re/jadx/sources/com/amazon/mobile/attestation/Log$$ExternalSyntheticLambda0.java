package com.amazon.mobile.attestation;

import androidx.compose.material.AnchoredDraggableState;
import androidx.compose.runtime.saveable.SaverScope;
import com.amazon.rabbit.remoteconfig.dao.ConfigQueries;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class Log$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Log$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Log.e$lambda$0((String) obj, (Throwable) obj2);
            case 1:
                return AnchoredDraggableState.Companion.Saver$lambda$0((SaverScope) obj, (AnchoredDraggableState) obj2);
            default:
                return ConfigQueries.getAllConfigCache$lambda$1((String) obj, (String) obj2);
        }
    }
}
