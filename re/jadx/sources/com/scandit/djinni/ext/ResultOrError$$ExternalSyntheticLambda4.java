package com.scandit.djinni.ext;

import android.os.Parcel;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ResultOrError$$ExternalSyntheticLambda4 implements ResultOrError.ResultHandler {
    public static Iterator m(Parcel parcel, Map map) {
        parcel.writeInt(map.size());
        return map.entrySet().iterator();
    }

    @Override // com.scandit.djinni.ext.ResultOrError.ResultHandler
    public Object apply(Object obj) {
        return ResultOrError.lambda$errorOrNull$6(obj);
    }
}
