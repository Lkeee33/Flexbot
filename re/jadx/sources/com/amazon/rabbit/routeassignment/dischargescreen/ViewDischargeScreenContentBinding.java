package com.amazon.rabbit.routeassignment.dischargescreen;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.routeassignment.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewDischargeScreenContentBinding.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/ViewDischargeScreenContentBinding;", "", "topImage", "Landroid/widget/ImageView;", "titleText", "Lcom/amazon/meridian/text/MeridianText;", "subtitleText", "contentText", "bottomContainer", "Landroid/widget/LinearLayout;", "<init>", "(Landroid/widget/ImageView;Lcom/amazon/meridian/text/MeridianText;Lcom/amazon/meridian/text/MeridianText;Lcom/amazon/meridian/text/MeridianText;Landroid/widget/LinearLayout;)V", "getTopImage", "()Landroid/widget/ImageView;", "getTitleText", "()Lcom/amazon/meridian/text/MeridianText;", "getSubtitleText", "getContentText", "getBottomContainer", "()Landroid/widget/LinearLayout;", "Companion", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewDischargeScreenContentBinding {
    private final LinearLayout bottomContainer;
    private final MeridianText contentText;
    private final MeridianText subtitleText;
    private final MeridianText titleText;
    private final ImageView topImage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ViewDischargeScreenContentBinding.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/ViewDischargeScreenContentBinding$Companion;", "", "<init>", "()V", "inflate", "Lcom/amazon/rabbit/routeassignment/dischargescreen/ViewDischargeScreenContentBinding;", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ViewDischargeScreenContentBinding inflate(LayoutInflater inflater, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            inflater.inflate(R.layout.view_discharge_screen, parent, true);
            View viewFindViewById = parent.findViewById(R.id.top_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById;
            View viewFindViewById2 = parent.findViewById(R.id.title_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            MeridianText meridianText = (MeridianText) viewFindViewById2;
            View viewFindViewById3 = parent.findViewById(R.id.subtitle_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            MeridianText meridianText2 = (MeridianText) viewFindViewById3;
            View viewFindViewById4 = parent.findViewById(R.id.content_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            MeridianText meridianText3 = (MeridianText) viewFindViewById4;
            View viewFindViewById5 = parent.findViewById(R.id.bottom_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            return new ViewDischargeScreenContentBinding(imageView, meridianText, meridianText2, meridianText3, (LinearLayout) viewFindViewById5, null);
        }
    }

    private ViewDischargeScreenContentBinding(ImageView imageView, MeridianText meridianText, MeridianText meridianText2, MeridianText meridianText3, LinearLayout linearLayout) {
        this.topImage = imageView;
        this.titleText = meridianText;
        this.subtitleText = meridianText2;
        this.contentText = meridianText3;
        this.bottomContainer = linearLayout;
    }

    public /* synthetic */ ViewDischargeScreenContentBinding(ImageView imageView, MeridianText meridianText, MeridianText meridianText2, MeridianText meridianText3, LinearLayout linearLayout, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageView, meridianText, meridianText2, meridianText3, linearLayout);
    }

    public final LinearLayout getBottomContainer() {
        return this.bottomContainer;
    }

    public final MeridianText getContentText() {
        return this.contentText;
    }

    public final MeridianText getSubtitleText() {
        return this.subtitleText;
    }

    public final MeridianText getTitleText() {
        return this.titleText;
    }

    public final ImageView getTopImage() {
        return this.topImage;
    }
}
