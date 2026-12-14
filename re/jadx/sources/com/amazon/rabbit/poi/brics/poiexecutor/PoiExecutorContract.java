package com.amazon.rabbit.poi.brics.poiexecutor;

import android.content.Context;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.poi.brics.detail.PoiDetailViewLayoutListener;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiExecutorContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003HÆ\u0003JK\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutorContract;", "", "context", "Lkotlin/Function0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "poiNavigation", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiNavigation;", "poiDetailViewLayoutListener", "Lcom/amazon/rabbit/poi/brics/detail/PoiDetailViewLayoutListener;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getContext", "()Lkotlin/jvm/functions/Function0;", "getPoiNavigation", "getPoiDetailViewLayoutListener", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiExecutorContract {
    private final Function0<WeakReference<Context>> context;
    private final Function0<WeakReference<PoiDetailViewLayoutListener>> poiDetailViewLayoutListener;
    private final Function0<WeakReference<PoiNavigation>> poiNavigation;

    /* JADX WARN: Multi-variable type inference failed */
    public PoiExecutorContract(Function0<? extends WeakReference<Context>> context, Function0<? extends WeakReference<PoiNavigation>> poiNavigation, Function0<? extends WeakReference<PoiDetailViewLayoutListener>> poiDetailViewLayoutListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiNavigation, "poiNavigation");
        Intrinsics.checkNotNullParameter(poiDetailViewLayoutListener, "poiDetailViewLayoutListener");
        this.context = context;
        this.poiNavigation = poiNavigation;
        this.poiDetailViewLayoutListener = poiDetailViewLayoutListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PoiExecutorContract copy$default(PoiExecutorContract poiExecutorContract, Function0 function0, Function0 function1, Function0 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function0 = poiExecutorContract.context;
        }
        if ((i2 & 2) != 0) {
            function1 = poiExecutorContract.poiNavigation;
        }
        if ((i2 & 4) != 0) {
            function2 = poiExecutorContract.poiDetailViewLayoutListener;
        }
        return poiExecutorContract.copy(function0, function1, function2);
    }

    public final Function0<WeakReference<Context>> component1() {
        return this.context;
    }

    public final Function0<WeakReference<PoiNavigation>> component2() {
        return this.poiNavigation;
    }

    public final Function0<WeakReference<PoiDetailViewLayoutListener>> component3() {
        return this.poiDetailViewLayoutListener;
    }

    public final PoiExecutorContract copy(Function0<? extends WeakReference<Context>> context, Function0<? extends WeakReference<PoiNavigation>> poiNavigation, Function0<? extends WeakReference<PoiDetailViewLayoutListener>> poiDetailViewLayoutListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiNavigation, "poiNavigation");
        Intrinsics.checkNotNullParameter(poiDetailViewLayoutListener, "poiDetailViewLayoutListener");
        return new PoiExecutorContract(context, poiNavigation, poiDetailViewLayoutListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiExecutorContract)) {
            return false;
        }
        PoiExecutorContract poiExecutorContract = (PoiExecutorContract) other;
        return Intrinsics.areEqual(this.context, poiExecutorContract.context) && Intrinsics.areEqual(this.poiNavigation, poiExecutorContract.poiNavigation) && Intrinsics.areEqual(this.poiDetailViewLayoutListener, poiExecutorContract.poiDetailViewLayoutListener);
    }

    public final Function0<WeakReference<Context>> getContext() {
        return this.context;
    }

    public final Function0<WeakReference<PoiDetailViewLayoutListener>> getPoiDetailViewLayoutListener() {
        return this.poiDetailViewLayoutListener;
    }

    public final Function0<WeakReference<PoiNavigation>> getPoiNavigation() {
        return this.poiNavigation;
    }

    public int hashCode() {
        return this.poiDetailViewLayoutListener.hashCode() + GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(this.context.hashCode() * 31, 31, this.poiNavigation);
    }

    public String toString() {
        return "PoiExecutorContract(context=" + this.context + ", poiNavigation=" + this.poiNavigation + ", poiDetailViewLayoutListener=" + this.poiDetailViewLayoutListener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
