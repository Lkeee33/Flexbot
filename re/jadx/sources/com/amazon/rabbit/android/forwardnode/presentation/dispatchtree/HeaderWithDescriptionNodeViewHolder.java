package com.amazon.rabbit.android.forwardnode.presentation.dispatchtree;

import android.view.View;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.forwardnode.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DispatchTreeViewHolders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/dispatchtree/HeaderWithDescriptionNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/forwardnode/presentation/dispatchtree/HeaderWithDescriptionRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "header", "Lcom/amazon/meridian/text/MeridianText;", MetricsConstants.DESCRIPTION, "getDescription", "()Lcom/amazon/meridian/text/MeridianText;", "doRender", "", "value", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeaderWithDescriptionNodeViewHolder extends RenderingViewHolder<HeaderWithDescriptionRow> {
    private final MeridianText description;
    private final MeridianText header;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderWithDescriptionNodeViewHolder(View view) {
        super(HeaderWithDescriptionRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.header_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.header = (MeridianText) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.description_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.description = (MeridianText) viewFindViewById2;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(HeaderWithDescriptionRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.header.setText(value.getHeaderText());
        this.description.setText(value.getDescriptionText());
    }

    public final MeridianText getDescription() {
        return this.description;
    }
}
