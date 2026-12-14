package com.amazon.meridian.compose.text;

import androidx.compose.runtime.Composer;
import com.amazon.rabbit.dvic.kmp.impl.ui.BottomShadowLayoutContainerKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda6(int i2, int i3) {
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
                return PreviewsKt.SecondaryText$lambda$4(i3, composer, iIntValue);
            case 1:
                return com.amazon.meridian.compose.input.PreviewsKt.InputLargeErrorEnabledWithTextFocused$lambda$22(i3, composer, iIntValue);
            default:
                return BottomShadowLayoutContainerKt.ShadowButtonPreview$lambda$0(i3, composer, iIntValue);
        }
    }
}
