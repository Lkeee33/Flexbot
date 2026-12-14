package com.amazon.rabbit.android.data.deg;

import com.amazon.bivisandroidkeyattestationsource.AuthorizationList;
import java.util.List;
import java.util.function.Function;
import org.bouncycastle.asn1.DEROctetString;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ItinerarySyncManagerImpl$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ItinerarySyncManagerImpl$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((List) obj).stream();
            default:
                return AuthorizationList.lambda$toAsn1Sequence$7((DEROctetString) obj);
        }
    }
}
