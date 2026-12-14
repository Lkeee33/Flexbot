package com.amazon.rabbit.android.lasthundredyards.notes.brics.dialog;

import android.content.Intent;
import com.amazon.rabbit.android.presentation.unabletodeliver.UtdReturnsExternalActivityLauncher;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DiffCallback$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DiffCallback$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(DiffCallback.areContentsTheSame$lambda$0(obj, obj2));
            default:
                return UtdReturnsExternalActivityLauncher.accessCodesLauncher$lambda$0(((Boolean) obj).booleanValue(), (Intent) obj2);
        }
    }
}
