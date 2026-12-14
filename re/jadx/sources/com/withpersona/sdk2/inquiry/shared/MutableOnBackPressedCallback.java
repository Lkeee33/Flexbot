package com.withpersona.sdk2.inquiry.shared;

import android.view.View;
import androidx.activity.OnBackPressedCallback;
import b.d0$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewSetBackHandler.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/MutableOnBackPressedCallback;", "Landroidx/activity/OnBackPressedCallback;", "Landroid/view/View$OnAttachStateChangeListener;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MutableOnBackPressedCallback extends OnBackPressedCallback implements View.OnAttachStateChangeListener {
    public Function0<Unit> handler;

    public MutableOnBackPressedCallback() {
        super(false);
        this.handler = new d0$$ExternalSyntheticLambda0(8);
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void handleOnBackPressed() {
        this.handler.invoke();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        setEnabled(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        setEnabled(false);
    }
}
