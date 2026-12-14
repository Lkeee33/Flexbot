package com.amazon.rabbit.android.shared.view;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolbarActionItem.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/ToolbarActionItem;", "", "actionItemLayout", "", "onClickListener", "Landroid/view/View$OnClickListener;", "<init>", "(ILandroid/view/View$OnClickListener;)V", "getActionItemLayout", "()I", "getOnClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ToolbarActionItem {
    public static final int $stable = 8;
    private final int actionItemLayout;
    private final View.OnClickListener onClickListener;

    public ToolbarActionItem(int i2, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.actionItemLayout = i2;
        this.onClickListener = onClickListener;
    }

    public static /* synthetic */ ToolbarActionItem copy$default(ToolbarActionItem toolbarActionItem, int i2, View.OnClickListener onClickListener, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = toolbarActionItem.actionItemLayout;
        }
        if ((i3 & 2) != 0) {
            onClickListener = toolbarActionItem.onClickListener;
        }
        return toolbarActionItem.copy(i2, onClickListener);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getActionItemLayout() {
        return this.actionItemLayout;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final View.OnClickListener getOnClickListener() {
        return this.onClickListener;
    }

    public final ToolbarActionItem copy(int actionItemLayout, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        return new ToolbarActionItem(actionItemLayout, onClickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarActionItem)) {
            return false;
        }
        ToolbarActionItem toolbarActionItem = (ToolbarActionItem) other;
        return this.actionItemLayout == toolbarActionItem.actionItemLayout && Intrinsics.areEqual(this.onClickListener, toolbarActionItem.onClickListener);
    }

    public final int getActionItemLayout() {
        return this.actionItemLayout;
    }

    public final View.OnClickListener getOnClickListener() {
        return this.onClickListener;
    }

    public int hashCode() {
        return this.onClickListener.hashCode() + (Integer.hashCode(this.actionItemLayout) * 31);
    }

    public String toString() {
        return "ToolbarActionItem(actionItemLayout=" + this.actionItemLayout + ", onClickListener=" + this.onClickListener + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
