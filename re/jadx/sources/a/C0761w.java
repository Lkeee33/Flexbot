package a;

import d.C3283e;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0761w implements Function6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0761w f296a = new C0761w();

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        String blocklistId = ((C3283e) obj).f7787a;
        int i2 = ((d.t) obj2).f7815a;
        int iIntValue = ((Number) obj3).intValue();
        String fullPacket = (String) obj4;
        String incrementPacket = (String) obj5;
        String customerSystemId_ = (String) obj6;
        Intrinsics.checkNotNullParameter(blocklistId, "blocklistId");
        Intrinsics.checkNotNullParameter(fullPacket, "fullPacket");
        Intrinsics.checkNotNullParameter(incrementPacket, "incrementPacket");
        Intrinsics.checkNotNullParameter(customerSystemId_, "customerSystemId_");
        return new C0741g(blocklistId, i2, iIntValue, fullPacket, incrementPacket, customerSystemId_);
    }
}
