package com.amazon.bivisandroidkeyattestationsource;

import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class AuthorizationList$$ExternalSyntheticLambda33 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AuthorizationList$$ExternalSyntheticLambda33(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                ((AuthorizationList.Builder) obj2).setAttestationIdProduct((ByteString) obj);
                break;
            default:
                ((ArrayList) obj2).add((String) obj);
                break;
        }
    }
}
