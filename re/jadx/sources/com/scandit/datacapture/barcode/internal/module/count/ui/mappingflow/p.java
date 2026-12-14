package com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow;

import android.content.Context;
import android.view.ViewGroup;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.N;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class p extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f4622a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, int i2) {
        super(1);
        this.$r8$classId = i2;
        this.f4622a = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Context context = (Context) obj;
                Intrinsics.checkNotNullParameter(context, "context");
                m mVar = new m(context);
                r rVar = (r) this.f4622a;
                mVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                rVar.f4625b = mVar;
                return mVar;
            default:
                ((N) this.f4622a).a(((Number) obj).intValue());
                return Unit.INSTANCE;
        }
    }
}
