package com.amazon.rabbit.android.compliance.driverslicense.scan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.amazon.rabbit.android.compliance.R;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanDLView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent;", "getDispatcher$RabbitDriverDocumentVerification_Android_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitDriverDocumentVerification_Android_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "render", "", "viewState", "Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLViewState;", "render$RabbitDriverDocumentVerification_Android_release", "getScanLayout", "Landroid/view/ViewGroup;", "getScanLayout$RabbitDriverDocumentVerification_Android_release", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanDLView extends FrameLayout {
    public EventDispatcher<? super ScanDLEvent> dispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDLView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.fragment_doc_compliance_dl_scan, this);
    }

    public final EventDispatcher<ScanDLEvent> getDispatcher$RabbitDriverDocumentVerification_Android_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final ViewGroup getScanLayout$RabbitDriverDocumentVerification_Android_release() {
        View viewFindViewById = findViewById(R.id.scan_camera_framelayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    public final void render$RabbitDriverDocumentVerification_Android_release(ScanDLViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
    }

    public final void setDispatcher$RabbitDriverDocumentVerification_Android_release(EventDispatcher<? super ScanDLEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}
