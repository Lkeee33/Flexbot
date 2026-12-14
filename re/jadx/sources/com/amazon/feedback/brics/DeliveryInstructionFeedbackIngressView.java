package com.amazon.feedback.brics;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.deliveryinstructionfeedbackingress.R;
import com.amazon.rabbit.android.deliveryinstructionfeedbackingress.databinding.ReportAProblemLayoutBinding;
import com.amazon.rabbit.android.shared.dialog.SupportFullscreenDialog$$ExternalSyntheticLambda0;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.icon.MeridianIconExtensionKt;
import com.amazon.rds.icon.RDSIcon;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryInstructionFeedbackIngressView.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b J\u0015\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/feedback/brics/DeliveryInstructionFeedbackIngressView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/feedback/brics/DeliveryInstructionFeedbackIngressEvent;", "getDispatcher", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher", "(Lcom/amazon/simplex/EventDispatcher;)V", "value", "", "isGeoStudioTreatment", "isGeoStudioTreatment$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "()Z", "binding", "Lcom/amazon/rabbit/android/deliveryinstructionfeedbackingress/databinding/ReportAProblemLayoutBinding;", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon;", "buttonText", "Lcom/amazon/meridian/text/MeridianText;", "setGeoStudioTreatment", "", "setGeoStudioTreatment$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "render", "viewState", "Lcom/amazon/feedback/brics/DeliveryInstructionFeedbackIngressViewState;", "render$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryInstructionFeedbackIngressView extends LinearLayout {
    private final ReportAProblemLayoutBinding binding;
    private final MeridianText buttonText;
    private EventDispatcher<? super DeliveryInstructionFeedbackIngressEvent> dispatcher;
    private final MeridianIcon icon;
    private boolean isGeoStudioTreatment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryInstructionFeedbackIngressView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ReportAProblemLayoutBinding reportAProblemLayoutBindingInflate = ReportAProblemLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(reportAProblemLayoutBindingInflate, "inflate(...)");
        this.binding = reportAProblemLayoutBindingInflate;
        MeridianIcon meridianIcon = reportAProblemLayoutBindingInflate.meridianIcon;
        Intrinsics.checkNotNullExpressionValue(meridianIcon, "meridianIcon");
        this.icon = meridianIcon;
        MeridianText buttonText = reportAProblemLayoutBindingInflate.buttonText;
        Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
        this.buttonText = buttonText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryInstructionFeedbackIngressView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ReportAProblemLayoutBinding reportAProblemLayoutBindingInflate = ReportAProblemLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(reportAProblemLayoutBindingInflate, "inflate(...)");
        this.binding = reportAProblemLayoutBindingInflate;
        MeridianIcon meridianIcon = reportAProblemLayoutBindingInflate.meridianIcon;
        Intrinsics.checkNotNullExpressionValue(meridianIcon, "meridianIcon");
        this.icon = meridianIcon;
        MeridianText buttonText = reportAProblemLayoutBindingInflate.buttonText;
        Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
        this.buttonText = buttonText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryInstructionFeedbackIngressView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ReportAProblemLayoutBinding reportAProblemLayoutBindingInflate = ReportAProblemLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(reportAProblemLayoutBindingInflate, "inflate(...)");
        this.binding = reportAProblemLayoutBindingInflate;
        MeridianIcon meridianIcon = reportAProblemLayoutBindingInflate.meridianIcon;
        Intrinsics.checkNotNullExpressionValue(meridianIcon, "meridianIcon");
        this.icon = meridianIcon;
        MeridianText buttonText = reportAProblemLayoutBindingInflate.buttonText;
        Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
        this.buttonText = buttonText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$0(DeliveryInstructionFeedbackIngressView deliveryInstructionFeedbackIngressView, View view) {
        EventDispatcher<? super DeliveryInstructionFeedbackIngressEvent> eventDispatcher = deliveryInstructionFeedbackIngressView.dispatcher;
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(DeliveryInstructionFeedbackIngressEvent.ButtonTapped.INSTANCE);
        }
    }

    public final EventDispatcher<DeliveryInstructionFeedbackIngressEvent> getDispatcher() {
        return this.dispatcher;
    }

    /* JADX INFO: renamed from: isGeoStudioTreatment$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release, reason: from getter */
    public final boolean getIsGeoStudioTreatment() {
        return this.isGeoStudioTreatment;
    }

    public final void render$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release(DeliveryInstructionFeedbackIngressViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        setOnClickListener(new SupportFullscreenDialog$$ExternalSyntheticLambda0(this, 1));
        if (this.isGeoStudioTreatment) {
            this.buttonText.setText(getContext().getString(R.string.improve_the_map));
            this.icon.setCustomIcon(ContextCompat.getDrawable(getContext(), R.drawable.ic_geostudio_edit_location));
        } else {
            this.buttonText.setText(viewState.getButtonString());
            this.icon.setCustomIcon(null);
            MeridianIconExtensionKt.setRdsIcon(this.icon, RDSIcon.REPORT);
        }
    }

    public final void setDispatcher(EventDispatcher<? super DeliveryInstructionFeedbackIngressEvent> eventDispatcher) {
        this.dispatcher = eventDispatcher;
    }

    public final void setGeoStudioTreatment$RabbitDeliveryInstructionFeedbackIngress_Kotlin_release(boolean value) {
        this.isGeoStudioTreatment = value;
    }
}
