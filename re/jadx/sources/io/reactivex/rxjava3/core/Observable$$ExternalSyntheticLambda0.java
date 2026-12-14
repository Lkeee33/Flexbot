package io.reactivex.rxjava3.core;

import com.google.common.collect.ImmutableSortedSet;
import java.util.function.Function;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class Observable$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Observable$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Observable.just(obj);
            case 1:
                return (ASN1Integer) ASN1Integer.class.cast((ASN1Object) obj);
            default:
                return ((ImmutableSortedSet.Builder) obj).build();
        }
    }
}
