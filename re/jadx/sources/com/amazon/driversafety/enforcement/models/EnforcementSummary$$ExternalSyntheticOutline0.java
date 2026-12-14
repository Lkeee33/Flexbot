package com.amazon.driversafety.enforcement.models;

import android.os.Parcel;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class EnforcementSummary$$ExternalSyntheticOutline0 {
    public static Iterator m(List list, Parcel parcel) {
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static void m(Gson gson, Object obj, CancellableContinuation cancellableContinuation) {
        cancellableContinuation.resumeWith(Result.m21538constructorimpl(gson.toJsonTree(obj)));
    }

    public static void m(Exception exc, CancellableContinuation cancellableContinuation) {
        cancellableContinuation.resumeWith(Result.m21538constructorimpl(ResultKt.createFailure(exc)));
    }
}
