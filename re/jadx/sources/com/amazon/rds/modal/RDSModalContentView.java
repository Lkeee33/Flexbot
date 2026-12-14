package com.amazon.rds.modal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.ContentSpacing;
import com.amazon.rds.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSModalContentView.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0019J\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"J\r\u0010#\u001a\u00020\u001eH\u0000¢\u0006\u0002\b$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u000b*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/rds/modal/RDSModalContentView;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "contentAlignmentType", "Lcom/amazon/rds/modal/RDSContentAlignmentType;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "defaultView", "kotlin.jvm.PlatformType", "modalImage", "Landroid/widget/ImageView;", "modalHeader", "Lcom/amazon/meridian/text/MeridianText;", "modalBody", "modalCustomView", "Landroid/widget/LinearLayout;", "setImage", "", "resId", "", "setHeader", "text", "", "setBody", ExtendedNewsfeedRow.BODY, "setCustomView", "view", "Landroid/view/View;", "setContentAlign", "setCustomSpacing", "contentSpacing", "Lcom/amazon/rds/ContentSpacing;", "getView", "getView$RDSCustomComponentsAndroid_release", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSModalContentView {
    private RDSContentAlignmentType contentAlignmentType;
    private final Context context;
    private final ConstraintLayout defaultView;
    private final MeridianText modalBody;
    private final LinearLayout modalCustomView;
    private final MeridianText modalHeader;
    private final ImageView modalImage;
    private final ConstraintLayout rootView;

    /* JADX INFO: compiled from: RDSModalContentView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RDSContentAlignmentType.values().length];
            try {
                iArr[RDSContentAlignmentType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RDSModalContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.contentAlignmentType = RDSContentAlignmentType.START;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_rds_modal_content, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.rootView = constraintLayout;
        this.defaultView = (ConstraintLayout) constraintLayout.findViewById(R.id.default_view);
        this.modalImage = (ImageView) constraintLayout.findViewById(R.id.rds_image);
        this.modalHeader = (MeridianText) constraintLayout.findViewById(R.id.rds_modal_header);
        this.modalBody = (MeridianText) constraintLayout.findViewById(R.id.rds_modal_body);
        this.modalCustomView = (LinearLayout) constraintLayout.findViewById(R.id.rds_modal_custom);
    }

    public final View getView$RDSCustomComponentsAndroid_release() {
        if (WhenMappings.$EnumSwitchMapping$0[this.contentAlignmentType.ordinal()] == 1) {
            this.modalHeader.setTextAlignment(4);
            this.modalBody.setTextAlignment(4);
        } else {
            this.modalHeader.setTextAlignment(2);
            this.modalBody.setTextAlignment(2);
        }
        return this.rootView;
    }

    public final void setBody(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.modalBody.setText(body);
        this.modalBody.setVisibility(0);
    }

    public final void setContentAlign(RDSContentAlignmentType contentAlignmentType) {
        Intrinsics.checkNotNullParameter(contentAlignmentType, "contentAlignmentType");
        this.contentAlignmentType = contentAlignmentType;
    }

    public final void setCustomSpacing(ContentSpacing contentSpacing) {
        Intrinsics.checkNotNullParameter(contentSpacing, "contentSpacing");
        ViewGroup.LayoutParams layoutParams = this.defaultView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(contentSpacing.getValue());
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    public final void setCustomView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.modalCustomView.addView(view);
        this.modalCustomView.setVisibility(0);
    }

    public final void setHeader(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.modalHeader.setText(text);
        this.modalHeader.setVisibility(0);
    }

    public final void setImage(@DrawableRes int resId) {
        this.modalImage.setImageResource(resId);
        this.modalImage.setVisibility(0);
    }
}
