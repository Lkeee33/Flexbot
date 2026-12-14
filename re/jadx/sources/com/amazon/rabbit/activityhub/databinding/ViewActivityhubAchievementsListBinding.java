package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubAchievementsListBinding implements ViewBinding {

    @NonNull
    public final ExpandableListView achievementsListList;

    @NonNull
    private final ExpandableListView rootView;

    private ViewActivityhubAchievementsListBinding(@NonNull ExpandableListView expandableListView, @NonNull ExpandableListView expandableListView2) {
        this.rootView = expandableListView;
        this.achievementsListList = expandableListView2;
    }

    @NonNull
    public static ViewActivityhubAchievementsListBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ExpandableListView expandableListView = (ExpandableListView) view;
        return new ViewActivityhubAchievementsListBinding(expandableListView, expandableListView);
    }

    @NonNull
    public static ViewActivityhubAchievementsListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubAchievementsListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_achievements_list, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ExpandableListView getRoot() {
        return this.rootView;
    }
}
