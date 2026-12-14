package com.scandit.djinni;

import java.util.HashMap;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class Outcome$$ExternalSyntheticLambda6 implements Outcome.ResultHandler {
    public static Integer m(int i2, Integer num, String str, String str2, HashMap map) {
        map.put(num, str);
        Integer numValueOf = Integer.valueOf(i2);
        map.put(numValueOf, str2);
        return numValueOf;
    }

    @Override // com.scandit.djinni.Outcome.ResultHandler
    public Object apply(Object obj) {
        return Outcome.lambda$errorOrNull$6(obj);
    }
}
