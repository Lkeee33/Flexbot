package com.amazon.rabbit.android.shared.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.window.reflection.WindowExtensionsConstants;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.maps.engagement.views.CustomTable$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.shared.databinding.DialogSpotlightBinding;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.facebook.react.uimanager.ViewProps;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpotlightDialog.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u0001:\u0003&'(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0015H\u0016R\u0012\u0010\u0004\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/SpotlightDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "anchorId", "", "buttonId", "descriptionLayout", ViewProps.MARGIN_START, ViewProps.MARGIN_END, "topMargin", "bottomMargin", "radius", "", "centerX", "centerY", "spotlight", "Lcom/amazon/rabbit/android/shared/view/SpotlightWidget;", DeeplinkManagerKt.VALID_HOST, "Lcom/amazon/rabbit/android/shared/view/SpotlightDialog$Callbacks;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onAttach", "context", "Landroid/content/Context;", "onStart", "updateMargins", "layoutParams", "Landroid/widget/RelativeLayout$LayoutParams;", "onDetach", "Builder", "Callbacks", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpotlightDialog extends DialogFragment {
    private static final int INVALID = -1;
    private static final String SPOTLIGHT_ANCHOR_ID;
    private static final String SPOTLIGHT_BUTTON_ID;
    private static final String SPOTLIGHT_CENTER_X;
    private static final String SPOTLIGHT_CENTER_Y;
    private static final String SPOTLIGHT_DESCRIPTION_LAYOUT;
    private static final String SPOTLIGHT_MARGIN_BOTTOM;
    private static final String SPOTLIGHT_MARGIN_END;
    private static final String SPOTLIGHT_MARGIN_START;
    private static final String SPOTLIGHT_MARGIN_TOP;
    private static final String SPOTLIGHT_RADIUS;
    public static final String TAG;
    private Callbacks callbacks;
    private float radius;
    private SpotlightWidget spotlight;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @IdRes
    private int anchorId = -1;

    @IdRes
    private int buttonId = -1;

    @LayoutRes
    private int descriptionLayout = -1;
    private int marginStart = -1;
    private int marginEnd = -1;
    private int topMargin = -1;
    private int bottomMargin = -1;
    private float centerX = 0.5f;
    private float centerY = 0.5f;

    /* JADX INFO: compiled from: SpotlightDialog.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nJE\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/SpotlightDialog$Builder;", "", "<init>", "()V", "arguments", "Landroid/os/Bundle;", "anchor", "anchorId", "", "centerX", "", "centerY", MetricsConstants.DESCRIPTION, WindowExtensionsConstants.LAYOUT_PACKAGE, "startMargin", "endMargin", "topMargin", "bottomMargin", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/shared/view/SpotlightDialog$Builder;", "dismissButton", "buttonId", "radius", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/shared/view/SpotlightDialog;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private final Bundle arguments = new Bundle();

        public static /* synthetic */ Builder anchor$default(Builder builder, int i2, float f2, float f3, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                f2 = 0.5f;
            }
            if ((i3 & 4) != 0) {
                f3 = 0.5f;
            }
            return builder.anchor(i2, f2, f3);
        }

        public static /* synthetic */ Builder description$default(Builder builder, int i2, Integer num, Integer num2, Integer num3, Integer num4, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                num = null;
            }
            if ((i3 & 4) != 0) {
                num2 = null;
            }
            if ((i3 & 8) != 0) {
                num3 = null;
            }
            if ((i3 & 16) != 0) {
                num4 = null;
            }
            return builder.description(i2, num, num2, num3, num4);
        }

        public final Builder anchor(@IdRes int anchorId, float centerX, float centerY) {
            Bundle bundle = this.arguments;
            Companion companion = SpotlightDialog.INSTANCE;
            bundle.putInt(companion.getSPOTLIGHT_ANCHOR_ID(), anchorId);
            this.arguments.putFloat(companion.getSPOTLIGHT_CENTER_X(), centerX);
            this.arguments.putFloat(companion.getSPOTLIGHT_CENTER_Y(), centerY);
            return this;
        }

        public final SpotlightDialog build() {
            SpotlightDialog spotlightDialog = new SpotlightDialog();
            spotlightDialog.setArguments(this.arguments);
            return spotlightDialog;
        }

        public final Builder description(@LayoutRes int layout, Integer startMargin, Integer endMargin, Integer topMargin, Integer bottomMargin) {
            Bundle bundle = this.arguments;
            Companion companion = SpotlightDialog.INSTANCE;
            bundle.putInt(companion.getSPOTLIGHT_DESCRIPTION_LAYOUT(), layout);
            if (startMargin != null) {
                this.arguments.putInt(companion.getSPOTLIGHT_MARGIN_START(), startMargin.intValue());
            }
            if (endMargin != null) {
                this.arguments.putInt(companion.getSPOTLIGHT_MARGIN_END(), endMargin.intValue());
            }
            if (topMargin != null) {
                this.arguments.putInt(companion.getSPOTLIGHT_MARGIN_TOP(), topMargin.intValue());
            }
            if (bottomMargin != null) {
                this.arguments.putInt(companion.getSPOTLIGHT_MARGIN_BOTTOM(), bottomMargin.intValue());
            }
            return this;
        }

        public final Builder dismissButton(@IdRes int buttonId) {
            this.arguments.putInt(SpotlightDialog.INSTANCE.getSPOTLIGHT_BUTTON_ID(), buttonId);
            return this;
        }

        public final Builder radius(float radius) {
            this.arguments.putFloat(SpotlightDialog.INSTANCE.getSPOTLIGHT_RADIUS(), radius);
            return this;
        }
    }

    /* JADX INFO: compiled from: SpotlightDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/SpotlightDialog$Callbacks;", "", "onSpotlightDismissed", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callbacks {
        void onSpotlightDismissed();
    }

    /* JADX INFO: compiled from: SpotlightDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/SpotlightDialog$Companion;", "", "<init>", "()V", "TAG", "", "SPOTLIGHT_ANCHOR_ID", "getSPOTLIGHT_ANCHOR_ID", "()Ljava/lang/String;", "SPOTLIGHT_DESCRIPTION_LAYOUT", "getSPOTLIGHT_DESCRIPTION_LAYOUT", "SPOTLIGHT_RADIUS", "getSPOTLIGHT_RADIUS", "SPOTLIGHT_CENTER_X", "getSPOTLIGHT_CENTER_X", "SPOTLIGHT_CENTER_Y", "getSPOTLIGHT_CENTER_Y", "SPOTLIGHT_BUTTON_ID", "getSPOTLIGHT_BUTTON_ID", "SPOTLIGHT_MARGIN_START", "getSPOTLIGHT_MARGIN_START", "SPOTLIGHT_MARGIN_END", "getSPOTLIGHT_MARGIN_END", "SPOTLIGHT_MARGIN_TOP", "getSPOTLIGHT_MARGIN_TOP", "SPOTLIGHT_MARGIN_BOTTOM", "getSPOTLIGHT_MARGIN_BOTTOM", "INVALID", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getSPOTLIGHT_ANCHOR_ID() {
            return SpotlightDialog.SPOTLIGHT_ANCHOR_ID;
        }

        public final String getSPOTLIGHT_BUTTON_ID() {
            return SpotlightDialog.SPOTLIGHT_BUTTON_ID;
        }

        public final String getSPOTLIGHT_CENTER_X() {
            return SpotlightDialog.SPOTLIGHT_CENTER_X;
        }

        public final String getSPOTLIGHT_CENTER_Y() {
            return SpotlightDialog.SPOTLIGHT_CENTER_Y;
        }

        public final String getSPOTLIGHT_DESCRIPTION_LAYOUT() {
            return SpotlightDialog.SPOTLIGHT_DESCRIPTION_LAYOUT;
        }

        public final String getSPOTLIGHT_MARGIN_BOTTOM() {
            return SpotlightDialog.SPOTLIGHT_MARGIN_BOTTOM;
        }

        public final String getSPOTLIGHT_MARGIN_END() {
            return SpotlightDialog.SPOTLIGHT_MARGIN_END;
        }

        public final String getSPOTLIGHT_MARGIN_START() {
            return SpotlightDialog.SPOTLIGHT_MARGIN_START;
        }

        public final String getSPOTLIGHT_MARGIN_TOP() {
            return SpotlightDialog.SPOTLIGHT_MARGIN_TOP;
        }

        public final String getSPOTLIGHT_RADIUS() {
            return SpotlightDialog.SPOTLIGHT_RADIUS;
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("SpotlightDialog", "getSimpleName(...)");
        TAG = "SpotlightDialog";
        SPOTLIGHT_ANCHOR_ID = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_ANCHOR_ID");
        SPOTLIGHT_DESCRIPTION_LAYOUT = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_DESCRIPTION_LAYOUT");
        SPOTLIGHT_RADIUS = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_RADIUS");
        SPOTLIGHT_CENTER_X = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_CENTER_X");
        SPOTLIGHT_CENTER_Y = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_CENTER_Y");
        SPOTLIGHT_BUTTON_ID = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_BUTTON_ID");
        SPOTLIGHT_MARGIN_START = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_MARGIN_START");
        SPOTLIGHT_MARGIN_END = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_MARGIN_END");
        SPOTLIGHT_MARGIN_TOP = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_MARGIN_TOP");
        SPOTLIGHT_MARGIN_BOTTOM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m("SpotlightDialog", ".SPOTLIGHT_MARGIN_BOTTOM");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0$0(SpotlightDialog spotlightDialog, View view) {
        spotlightDialog.dismiss();
        Callbacks callbacks = spotlightDialog.callbacks;
        if (callbacks != null) {
            callbacks.onSpotlightDismissed();
        }
    }

    private final void updateMargins(RelativeLayout.LayoutParams layoutParams) {
        int i2 = this.marginStart;
        if (i2 != -1) {
            layoutParams.setMarginStart(i2);
        }
        int i3 = this.marginEnd;
        if (i3 != -1) {
            layoutParams.setMarginEnd(i3);
        }
        int i4 = this.topMargin;
        if (i4 != -1) {
            layoutParams.topMargin = i4;
        }
        int i5 = this.bottomMargin;
        if (i5 != -1) {
            layoutParams.bottomMargin = i5;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.callbacks == null) {
            KeyEventDispatcher.Component activity = getActivity();
            Callbacks callbacks = null;
            Callbacks callbacks2 = activity instanceof Callbacks ? (Callbacks) activity : null;
            if (callbacks2 == null) {
                ActivityResultCaller parentFragment = getParentFragment();
                if (parentFragment instanceof Callbacks) {
                    callbacks = (Callbacks) parentFragment;
                }
            } else {
                callbacks = callbacks2;
            }
            this.callbacks = callbacks;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.anchorId = arguments.getInt(SPOTLIGHT_ANCHOR_ID, -1);
            this.radius = arguments.getFloat(SPOTLIGHT_RADIUS, this.radius);
            this.centerX = arguments.getFloat(SPOTLIGHT_CENTER_X, this.centerX);
            this.centerY = arguments.getFloat(SPOTLIGHT_CENTER_Y, this.centerY);
            this.descriptionLayout = arguments.getInt(SPOTLIGHT_DESCRIPTION_LAYOUT, -1);
            this.buttonId = arguments.getInt(SPOTLIGHT_BUTTON_ID, -1);
            this.marginStart = arguments.getInt(SPOTLIGHT_MARGIN_START, -1);
            this.marginEnd = arguments.getInt(SPOTLIGHT_MARGIN_END, -1);
            this.topMargin = arguments.getInt(SPOTLIGHT_MARGIN_TOP, -1);
            this.bottomMargin = arguments.getInt(SPOTLIGHT_MARGIN_BOTTOM, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewFindViewById;
        Window window;
        Window window2;
        Window window3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogSpotlightBinding dialogSpotlightBindingInflate = DialogSpotlightBinding.inflate(inflater, container, false);
        super.onCreateView(inflater, container, savedInstanceState);
        SpotlightWidget spotlightLayout = dialogSpotlightBindingInflate.spotlightLayout;
        Intrinsics.checkNotNullExpressionValue(spotlightLayout, "spotlightLayout");
        this.spotlight = spotlightLayout;
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.requestFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.clearFlags(2);
        }
        RelativeLayout root = dialogSpotlightBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        int i2 = this.descriptionLayout;
        if (i2 != -1) {
            View viewInflate = inflater.inflate(i2, (ViewGroup) root, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            updateMargins(layoutParams2);
            viewInflate.setLayoutParams(layoutParams2);
            root.addView(viewInflate);
            int i3 = this.buttonId;
            if (i3 != -1 && (viewFindViewById = root.findViewById(i3)) != null) {
                viewFindViewById.setOnClickListener(new CustomTable$$ExternalSyntheticLambda1(this, 4));
            }
        }
        RelativeLayout root2 = dialogSpotlightBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.callbacks = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (viewFindViewById = activity.findViewById(this.anchorId)) == null) {
            return;
        }
        SpotlightWidget spotlightWidget = this.spotlight;
        if (spotlightWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spotlight");
            spotlightWidget = null;
        }
        spotlightWidget.setAnchor(viewFindViewById, Float.valueOf(this.radius), this.centerX, this.centerY);
    }
}
