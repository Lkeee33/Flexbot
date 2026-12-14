package androidx.media3.common;

import android.os.Bundle;
import com.google.common.base.Function;
import com.google.common.collect.Range;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Format$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Format$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Label.fromBundle((Bundle) obj);
            default:
                return ((Range) obj).lowerBound;
        }
    }
}
