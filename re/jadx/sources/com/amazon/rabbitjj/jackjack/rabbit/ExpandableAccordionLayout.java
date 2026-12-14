package com.amazon.rabbitjj.jackjack.rabbit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandableAccordionLayout.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J$\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0011H\u0002J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0011H\u0016J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0011H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandableAccordionLayout;", "Landroid/widget/LinearLayout;", "Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel$Listener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "allowNoneExpanded", "", "getAllowNoneExpanded", "()Z", "setAllowNoneExpanded", "(Z)V", "panels", "", "Lcom/amazon/rabbitjj/jackjack/rabbit/ExpandablePanel;", "currentlyExpanded", "onFinishInflate", "", "addView", "child", "Landroid/view/View;", "index", "", "params", "Landroid/view/ViewGroup$LayoutParams;", "collectPanels", "register", "panel", "onToggleRequested", "onExpanded", "onCollapsed", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandableAccordionLayout extends LinearLayout implements ExpandablePanel.Listener {
    public static final int $stable = 8;
    private boolean allowNoneExpanded;
    private ExpandablePanel currentlyExpanded;
    private final List<ExpandablePanel> panels;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExpandableAccordionLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableAccordionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.allowNoneExpanded = true;
        this.panels = new ArrayList();
        setOrientation(1);
    }

    public /* synthetic */ ExpandableAccordionLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final void collectPanels() {
        this.panels.clear();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ExpandablePanel) {
                register((ExpandablePanel) childAt);
            }
        }
    }

    private final void register(ExpandablePanel panel) {
        if (this.panels.contains(panel)) {
            return;
        }
        this.panels.add(panel);
        panel.setListener(this);
        panel.collapse(false);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
        if (child instanceof ExpandablePanel) {
            register((ExpandablePanel) child);
        }
    }

    public final boolean getAllowNoneExpanded() {
        return this.allowNoneExpanded;
    }

    @Override // com.amazon.rabbitjj.jackjack.rabbit.ExpandablePanel.Listener
    public void onCollapsed(ExpandablePanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (Intrinsics.areEqual(this.currentlyExpanded, panel)) {
            Object obj = null;
            this.currentlyExpanded = null;
            if (this.allowNoneExpanded) {
                return;
            }
            for (Object obj2 : this.panels) {
                if (!Intrinsics.areEqual((ExpandablePanel) obj2, panel)) {
                    obj = obj2;
                    break;
                }
            }
            ExpandablePanel expandablePanel = (ExpandablePanel) obj;
            if (expandablePanel != null) {
                expandablePanel.expand(false);
                this.currentlyExpanded = expandablePanel;
            } else {
                panel.expand(false);
                this.currentlyExpanded = panel;
            }
        }
    }

    @Override // com.amazon.rabbitjj.jackjack.rabbit.ExpandablePanel.Listener
    public void onExpanded(ExpandablePanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (Intrinsics.areEqual(panel, this.currentlyExpanded)) {
            return;
        }
        ExpandablePanel expandablePanel = this.currentlyExpanded;
        if (expandablePanel != null) {
            expandablePanel.collapse(false);
        }
        this.currentlyExpanded = panel;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        collectPanels();
    }

    @Override // com.amazon.rabbitjj.jackjack.rabbit.ExpandablePanel.Listener
    public void onToggleRequested(ExpandablePanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (Intrinsics.areEqual(panel, this.currentlyExpanded) && this.allowNoneExpanded) {
            ExpandablePanel.collapse$default(panel, false, 1, null);
            this.currentlyExpanded = null;
        } else if (!Intrinsics.areEqual(panel, this.currentlyExpanded) || this.allowNoneExpanded) {
            ExpandablePanel expandablePanel = this.currentlyExpanded;
            if (expandablePanel != null) {
                ExpandablePanel.collapse$default(expandablePanel, false, 1, null);
            }
            ExpandablePanel.expand$default(panel, false, 1, null);
            this.currentlyExpanded = panel;
        }
    }

    public final void setAllowNoneExpanded(boolean z2) {
        this.allowNoneExpanded = z2;
    }
}
