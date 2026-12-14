package com.facebook.react.bridge;

import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DynamicFromMap$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DynamicFromMap$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(DynamicFromMap.asBoolean$lambda$1((ReadableMap) obj, (String) obj2));
            default:
                return TextFieldValue.Saver$lambda$0((SaverScope) obj, (TextFieldValue) obj2);
        }
    }
}
