package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.standingsV3.details.workhistory.chart.WorkHistoryBubble;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubStandingsV3WorkHistoryBubbleBinding implements ViewBinding {

    @NonNull
    private final WorkHistoryBubble rootView;

    @NonNull
    public final WorkHistoryBubble workHistoryGraphBubble;

    private ViewActivityhubStandingsV3WorkHistoryBubbleBinding(@NonNull WorkHistoryBubble workHistoryBubble, @NonNull WorkHistoryBubble workHistoryBubble2) {
        this.rootView = workHistoryBubble;
        this.workHistoryGraphBubble = workHistoryBubble2;
    }

    @NonNull
    public static ViewActivityhubStandingsV3WorkHistoryBubbleBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        WorkHistoryBubble workHistoryBubble = (WorkHistoryBubble) view;
        return new ViewActivityhubStandingsV3WorkHistoryBubbleBinding(workHistoryBubble, workHistoryBubble);
    }

    @NonNull
    public static ViewActivityhubStandingsV3WorkHistoryBubbleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubStandingsV3WorkHistoryBubbleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_standings_v3_work_history_bubble, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public WorkHistoryBubble getRoot() {
        return this.rootView;
    }
}
