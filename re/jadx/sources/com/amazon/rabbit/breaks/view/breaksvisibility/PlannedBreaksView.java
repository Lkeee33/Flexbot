package com.amazon.rabbit.breaks.view.breaksvisibility;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import com.amazon.meridian.sidemenu.MeridianSideMenu$$ExternalSyntheticLambda2;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.breaks.R;
import com.amazon.rds.list.RDSList;
import com.amazon.rds.list.adapter.RDSListAdapter;
import com.amazon.simplex.EventDispatcher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlannedBreaksView.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR#\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksEvent;", "getDispatcher$RabbitBreaks_Kotlin_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitBreaks_Kotlin_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "rdsList", "Lcom/amazon/rds/list/RDSList;", "kotlin.jvm.PlatformType", "getRdsList", "()Lcom/amazon/rds/list/RDSList;", "rdsList$delegate", "Lkotlin/Lazy;", "subtitle", "Lcom/amazon/meridian/text/MeridianText;", "getSubtitle", "()Lcom/amazon/meridian/text/MeridianText;", "subtitle$delegate", "render", "", "viewState", "Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState;", "render$RabbitBreaks_Kotlin_release", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlannedBreaksView extends ConstraintLayout {
    private EventDispatcher<? super PlannedBreaksEvent> dispatcher;

    /* JADX INFO: renamed from: rdsList$delegate, reason: from kotlin metadata */
    private final Lazy rdsList;

    /* JADX INFO: renamed from: subtitle$delegate, reason: from kotlin metadata */
    private final Lazy subtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlannedBreaksView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rdsList = LazyKt.lazy(new BitmapFactoryDecoder$$ExternalSyntheticLambda0(this, 13));
        this.subtitle = LazyKt.lazy(new MeridianSideMenu$$ExternalSyntheticLambda2(this, 10));
        LayoutInflater.from(context).inflate(R.layout.view_planned_breaks, this);
    }

    private final RDSList getRdsList() {
        return (RDSList) this.rdsList.getValue();
    }

    private final MeridianText getSubtitle() {
        return (MeridianText) this.subtitle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RDSList rdsList_delegate$lambda$0(PlannedBreaksView plannedBreaksView) {
        return (RDSList) plannedBreaksView.findViewById(R.id.planned_breaks_rds_list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText subtitle_delegate$lambda$0(PlannedBreaksView plannedBreaksView) {
        return (MeridianText) plannedBreaksView.findViewById(R.id.planned_breaks_subtitle);
    }

    public final EventDispatcher<PlannedBreaksEvent> getDispatcher$RabbitBreaks_Kotlin_release() {
        return this.dispatcher;
    }

    public final void render$RabbitBreaks_Kotlin_release(PlannedBreaksViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof PlannedBreaksViewState.InitializeView) {
            RDSList rdsList = getRdsList();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PlannedBreaksViewState.InitializeView initializeView = (PlannedBreaksViewState.InitializeView) viewState;
            rdsList.setAdapter(new RDSListAdapter(context, initializeView.getRdsListItems(), null, null, 12, null));
            String scheduleSubtitle = initializeView.getScheduleSubtitle();
            if (scheduleSubtitle == null) {
                getSubtitle().setVisibility(8);
            } else {
                getSubtitle().setText(scheduleSubtitle);
                getSubtitle().setVisibility(0);
            }
        }
    }

    public final void setDispatcher$RabbitBreaks_Kotlin_release(EventDispatcher<? super PlannedBreaksEvent> eventDispatcher) {
        this.dispatcher = eventDispatcher;
    }
}
