package com.amazon.rabbit.returns.business.endofroutesummary;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: EndOfRouteSummaryView.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class EndOfRouteSummaryView$setContentForView$policyString$1 extends FunctionReferenceImpl implements Function1<Integer, String> {
    public EndOfRouteSummaryView$setContentForView$policyString$1(Object obj) {
        super(1, obj, Context.class, "getString", "getString(I)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final String invoke(int i2) {
        return ((Context) this.receiver).getString(i2);
    }
}
