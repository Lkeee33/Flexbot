package com.kizitonwose.calendar.view.internal;

import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ItemContent<Day> {
    public final View footerView;
    public final View headerView;
    public final ViewGroup itemView;
    public final List<WeekHolder<Day>> weekHolders;

    public ItemContent(ViewGroup itemView, View view, View view2, List<WeekHolder<Day>> weekHolders) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(weekHolders, "weekHolders");
        this.itemView = itemView;
        this.headerView = view;
        this.footerView = view2;
        this.weekHolders = weekHolders;
    }

    public static ItemContent copy$default(ItemContent itemContent, ViewGroup itemView, View view, View view2, List weekHolders, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itemView = itemContent.itemView;
        }
        if ((i2 & 2) != 0) {
            view = itemContent.headerView;
        }
        if ((i2 & 4) != 0) {
            view2 = itemContent.footerView;
        }
        if ((i2 & 8) != 0) {
            weekHolders = itemContent.weekHolders;
        }
        itemContent.getClass();
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(weekHolders, "weekHolders");
        return new ItemContent(itemView, view, view2, weekHolders);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemContent)) {
            return false;
        }
        ItemContent itemContent = (ItemContent) obj;
        return Intrinsics.areEqual(this.itemView, itemContent.itemView) && Intrinsics.areEqual(this.headerView, itemContent.headerView) && Intrinsics.areEqual(this.footerView, itemContent.footerView) && Intrinsics.areEqual(this.weekHolders, itemContent.weekHolders);
    }

    public final int hashCode() {
        int iHashCode = this.itemView.hashCode() * 31;
        View view = this.headerView;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.footerView;
        return this.weekHolders.hashCode() + ((iHashCode2 + (view2 != null ? view2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ItemContent(itemView=" + this.itemView + ", headerView=" + this.headerView + ", footerView=" + this.footerView + ", weekHolders=" + this.weekHolders + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
