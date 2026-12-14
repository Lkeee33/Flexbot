package com.amazon.rabbit.android.thirdpartylockers.presentation.slotassigned;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.rabbit.android.shared.util.ResourceUtils;
import com.amazon.rabbit.android.thirdpartylockers.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotAssignedView.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefix", "Landroid/widget/TextView;", "subtitle", "lockerNumber", "render", "", "viewState", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedState;", "render$RabbitAndroid3PLockers_release", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SlotAssignedView extends FrameLayout {
    private final TextView lockerNumber;
    private final TextView prefix;
    private final TextView subtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlotAssignedView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_slot_assigned, this);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        View viewFindViewById = findViewById(R.id.assigned_prefix);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.prefix = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.assigned_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.assigned_locker_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.lockerNumber = textView;
        textView.setTextColor(ResourceUtils.getColorFromAttr$default(ResourceUtils.INSTANCE, context, R.attr.meridianThemeForegroundAccentDefault, null, false, 12, null));
    }

    public final void render$RabbitAndroid3PLockers_release(SlotAssignedState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof SlotAssignedState.Initial) {
            return;
        }
        if (!(viewState instanceof SlotAssignedState.Showing)) {
            throw new NoWhenBranchMatchedException();
        }
        SlotAssignedState.Showing showing = (SlotAssignedState.Showing) viewState;
        this.prefix.setText(showing.getPrefix());
        this.subtitle.setText(showing.getSubtitle());
        this.lockerNumber.setText(showing.getLockerNumber());
    }
}
