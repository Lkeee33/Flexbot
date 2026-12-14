package androidx.media3.common;

import com.google.common.base.Function;
import com.google.inject.internal.Annotations;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Format$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Format$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((Label) obj).toBundle();
            default:
                return Annotations.lambda$annotationToString$0(obj);
        }
    }
}
