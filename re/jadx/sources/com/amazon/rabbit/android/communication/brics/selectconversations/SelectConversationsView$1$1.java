package com.amazon.rabbit.android.communication.brics.selectconversations;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda2;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectConversationsView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/amazon/rabbit/android/communication/brics/selectconversations/SelectConversationsView$1$1", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "onChildViewAdded", "", "parent", "Landroid/view/View;", "child", "onChildViewRemoved", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectConversationsView$1$1 implements ViewGroup.OnHierarchyChangeListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onChildViewAdded$lambda$0$0(View view, View view2) {
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.removeView(view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View parent, View child) {
        if ((child instanceof ActionMenuView ? (ActionMenuView) child : null) == null || parent == null) {
            return;
        }
        parent.post(new SurfaceRequest$$ExternalSyntheticLambda2(2, parent, child));
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View parent, View child) {
    }
}
