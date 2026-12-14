package com.amazon.rabbit.android.presentation.displaymedia;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayMediaTreeRows.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displaymedia/DividerNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/presentation/displaymedia/DividerRow;", "view", "Lcom/amazon/meridian/divider/MeridianDivider;", "<init>", "(Lcom/amazon/meridian/divider/MeridianDivider;)V", "doRender", "", "value", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DividerNodeViewHolder extends RenderingViewHolder<DividerRow> {
    public static final int $stable = 8;
    private final MeridianDivider view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DividerNodeViewHolder(MeridianDivider view) {
        super(DividerRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(DividerRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.view.setSize(value.getSize());
    }
}
