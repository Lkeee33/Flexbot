package com.amazon.rabbit.android.robot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.robot.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewRobotFailedFeedbackBinding implements ViewBinding {

    @NonNull
    public final MeridianText feedbackCaption;

    @NonNull
    private final View rootView;

    private ViewRobotFailedFeedbackBinding(@NonNull View view, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.feedbackCaption = meridianText;
    }

    @NonNull
    public static ViewRobotFailedFeedbackBinding bind(@NonNull View view) {
        int i2 = R.id.feedback_caption;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            return new ViewRobotFailedFeedbackBinding(view, meridianText);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewRobotFailedFeedbackBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_robot_failed_feedback, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
