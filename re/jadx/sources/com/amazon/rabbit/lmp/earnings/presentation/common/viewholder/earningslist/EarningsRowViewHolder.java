package com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.earningslist;

import android.view.View;
import com.amazon.rabbit.lmp.earnings.R;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.DepositedEarningsInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.viewholder.EarningsListViewHolderData;
import com.amazon.rabbit.lmp.earnings.presentation.common.view.EarningsRowView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EarningsRowViewHolder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/viewholder/earningslist/EarningsRowViewHolder;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/viewholder/earningslist/EarningsListViewHolder;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/viewholder/EarningsListViewHolderData$EarningsRowData;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "earningsRowView", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/view/EarningsRowView;", "paymentCardDivider", "bind", "", "data", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarningsRowViewHolder extends EarningsListViewHolder<EarningsListViewHolderData.EarningsRowData> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int LAYOUT = R.layout.view_holder_earnings_row;
    private final EarningsRowView earningsRowView;
    private final View paymentCardDivider;

    /* JADX INFO: compiled from: EarningsRowViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/viewholder/earningslist/EarningsRowViewHolder$Companion;", "", "<init>", "()V", "LAYOUT", "", "getLAYOUT$LMPEarningsViewAndroidLibrary_release", "()I", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getLAYOUT$LMPEarningsViewAndroidLibrary_release() {
            return EarningsRowViewHolder.LAYOUT;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarningsRowViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.ev_earnings_row_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.earningsRowView = (EarningsRowView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.ev_payment_card_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.paymentCardDivider = viewFindViewById2;
    }

    @Override // com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.EarningsViewHolder
    public void bind(EarningsListViewHolderData.EarningsRowData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getProviderEarnings() instanceof DepositedEarningsInternal) {
            this.paymentCardDivider.setVisibility(0);
        } else {
            this.paymentCardDivider.setVisibility(8);
        }
        this.earningsRowView.bindData(data.getProviderEarnings(), data.getShowPaymentStatus());
    }
}
