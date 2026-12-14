package com.amazon.meridian.compose.tag;

import androidx.compose.runtime.Composer;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.ui.InitializingScreenKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda0(int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i3 = this.f$0;
        switch (i2) {
            case 0:
                return PreviewsKt.Tag$lambda$0(i3, composer, iIntValue);
            case 1:
                return InitializingScreenKt.InitializingScreen$lambda$1(i3, composer, iIntValue);
            default:
                return com.amazon.meridian.compose.input.PreviewsKt.InputLargeNoErrorEnabledFocused$lambda$14(i3, composer, iIntValue);
        }
    }
}
