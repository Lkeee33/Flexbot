package com.kizitonwose.calendar.view.internal;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.rabbit.android.performance.ScrollChangeDetector$$ExternalSyntheticLambda0;
import com.kizitonwose.calendar.view.MarginValues;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarLayoutManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/kizitonwose/calendar/view/internal/CalendarLayoutManager;", "IndexData", "DayData", "Landroidx/recyclerview/widget/LinearLayoutManager;", "CalendarSmoothScroller", "view_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CalendarLayoutManager<IndexData, DayData> extends LinearLayoutManager {
    public final RecyclerView calView;

    /* JADX INFO: compiled from: CalendarLayoutManager.kt */
    public final class CalendarSmoothScroller extends LinearSmoothScroller {
        public final DayData day;

        public CalendarSmoothScroller(int i2, DayData daydata) {
            super(CalendarLayoutManager.this.calView.getContext());
            this.day = daydata;
            setTargetPosition(i2);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateDxToMakeVisible(View view, int i2) {
            Intrinsics.checkNotNullParameter(view, "view");
            int iCalculateDxToMakeVisible = super.calculateDxToMakeVisible(view, i2);
            DayData daydata = this.day;
            return daydata == null ? iCalculateDxToMakeVisible : iCalculateDxToMakeVisible - CalendarLayoutManager.this.calculateDayViewOffsetInParent(daydata, view);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int calculateDyToMakeVisible(View view, int i2) {
            Intrinsics.checkNotNullParameter(view, "view");
            int iCalculateDyToMakeVisible = super.calculateDyToMakeVisible(view, i2);
            DayData daydata = this.day;
            return daydata == null ? iCalculateDyToMakeVisible : iCalculateDyToMakeVisible - CalendarLayoutManager.this.calculateDayViewOffsetInParent(daydata, view);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int getHorizontalSnapPreference() {
            return -1;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public final int getVerticalSnapPreference() {
            return -1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarLayoutManager(RecyclerView calView, int i2) {
        super(calView.getContext(), i2, false);
        Intrinsics.checkNotNullParameter(calView, "calView");
        this.calView = calView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToDay$lambda$1(CalendarLayoutManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.notifyScrollListenerIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToDay$lambda$3(CalendarLayoutManager this$0, int i2, Object obj) {
        View view;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this$0.calView.findViewHolderForAdapterPosition(i2);
        if (viewHolderFindViewHolderForAdapterPosition == null || (view = viewHolderFindViewHolderForAdapterPosition.itemView) == null) {
            return;
        }
        this$0.scrollToPositionWithOffset(i2, -this$0.calculateDayViewOffsetInParent(obj, view));
        this$0.calView.post(new ScrollChangeDetector$$ExternalSyntheticLambda0(this$0, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToDay$lambda$3$lambda$2(CalendarLayoutManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.notifyScrollListenerIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToIndex$lambda$0(CalendarLayoutManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.notifyScrollListenerIfNeeded();
    }

    public final int calculateDayViewOffsetInParent(DayData daydata, View view) {
        int i2;
        int i3;
        View viewFindViewWithTag = view.findViewWithTag(Integer.valueOf(getDayTag(daydata)));
        if (viewFindViewWithTag == null) {
            return 0;
        }
        Rect rect = new Rect();
        viewFindViewWithTag.getDrawingRect(rect);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewWithTag, rect);
        boolean z2 = getOrientation() == 1;
        MarginValues itemMargins = getItemMargins();
        if (z2) {
            i2 = rect.top;
            i3 = itemMargins.top;
        } else {
            i2 = rect.left;
            i3 = itemMargins.start;
        }
        return i2 + i3;
    }

    public abstract int getDayTag(DayData daydata);

    public abstract MarginValues getItemMargins();

    public abstract int getaDayAdapterPosition(DayData daydata);

    public abstract void notifyScrollListenerIfNeeded();

    public abstract boolean scrollPaged();

    /* JADX WARN: Multi-variable type inference failed */
    public final void scrollToDay(final Serializable serializable) {
        final int i2 = getaDayAdapterPosition(serializable);
        if (i2 == -1) {
            return;
        }
        scrollToPositionWithOffset(i2, 0);
        boolean zScrollPaged = scrollPaged();
        RecyclerView recyclerView = this.calView;
        if (zScrollPaged) {
            recyclerView.post(new Runnable() { // from class: com.kizitonwose.calendar.view.internal.CalendarLayoutManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CalendarLayoutManager.scrollToDay$lambda$1(this.f$0);
                }
            });
        } else {
            recyclerView.post(new Runnable() { // from class: com.kizitonwose.calendar.view.internal.CalendarLayoutManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CalendarLayoutManager.scrollToDay$lambda$3(this.f$0, i2, serializable);
                }
            });
        }
    }
}
