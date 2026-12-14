package com.amazon.rabbit.android.communication.brics.selectconversations;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationDecoration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Lkotlin/Function1;", "", "action", "doOnEachNextLayout", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "RabbitCommunication-android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConversationDecorationKt {
    public static final void doOnEachNextLayout(View view, final Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.amazon.rabbit.android.communication.brics.selectconversations.ConversationDecorationKt.doOnEachNextLayout.1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                Function1<View, Unit> function1 = action;
                Intrinsics.checkNotNull(view2);
                function1.invoke(view2);
            }
        });
    }
}
