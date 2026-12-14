package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.row;

import android.view.View;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.unifiedpickups.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanInstructionViewHolder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/row/ScanInstructionViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/row/ScanInstructionRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "instructionText", "Lcom/amazon/meridian/text/MeridianText;", "doRender", "", "value", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanInstructionViewHolder extends RenderingViewHolder<ScanInstructionRow> {
    private final MeridianText instructionText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanInstructionViewHolder(View view) {
        super(ScanInstructionRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.scan_instruction_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.instructionText = (MeridianText) viewFindViewById;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(ScanInstructionRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.instructionText.setText(value.getText());
    }
}
