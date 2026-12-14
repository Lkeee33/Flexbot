package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class DialogNotificationCenterBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final MeridianText taskRabbitNotificationCenterEmptyList;

    @NonNull
    public final RelativeLayout taskRabbitNotificationCenterLayout;

    @NonNull
    public final ListView taskRabbitNotificationCenterListView;

    @NonNull
    public final ToolbarWithCloseButtonBinding toolbar;

    private DialogNotificationCenterBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull RelativeLayout relativeLayout2, @NonNull ListView listView, @NonNull ToolbarWithCloseButtonBinding toolbarWithCloseButtonBinding) {
        this.rootView = relativeLayout;
        this.taskRabbitNotificationCenterEmptyList = meridianText;
        this.taskRabbitNotificationCenterLayout = relativeLayout2;
        this.taskRabbitNotificationCenterListView = listView;
        this.toolbar = toolbarWithCloseButtonBinding;
    }

    @NonNull
    public static DialogNotificationCenterBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.task_rabbit_notification_center_empty_list;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i2 = R.id.task_rabbit_notification_center_list_view;
            ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
            if (listView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.toolbar))) != null) {
                return new DialogNotificationCenterBinding(relativeLayout, meridianText, relativeLayout, listView, ToolbarWithCloseButtonBinding.bind(viewFindChildViewById));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogNotificationCenterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogNotificationCenterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_notification_center, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
