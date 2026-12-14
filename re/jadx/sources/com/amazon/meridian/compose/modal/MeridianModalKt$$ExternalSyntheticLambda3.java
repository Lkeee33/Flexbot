package com.amazon.meridian.compose.modal;

import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianModalKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ State f$0;

    public /* synthetic */ MeridianModalKt$$ExternalSyntheticLambda3(int i2, State state) {
        this.$r8$classId = i2;
        this.f$0 = state;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return MeridianModalKt.MeridianModal$lambda$15$lambda$14(this.f$0, (Modifier) obj);
            default:
                return Float.valueOf(ScrollableStateKt.rememberScrollableState$lambda$0$0(this.f$0, ((Float) obj).floatValue()));
        }
    }
}
