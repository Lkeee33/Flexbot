package com.amazon.rabbit.android.presentation.itinerary;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.payments.presentation.summary.CodTransactionListFragment;
import com.amazon.rabbit.android.presentation.itinerary.summary.ItinerarySummaryListFragment;
import com.amazon.rabbit.android.presentation.itinerary.summary.SummaryCategory;
import com.amazon.rabbit.payments.common.TransactionType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItinerarySummaryFragmentFactoryImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/ItinerarySummaryFragmentFactoryImpl;", "Lcom/amazon/rabbit/android/presentation/itinerary/ItinerarySummaryFragmentFactory;", "<init>", "()V", "createFragmentForCategory", "Landroidx/fragment/app/Fragment;", "summaryCategory", "Lcom/amazon/rabbit/android/presentation/itinerary/summary/SummaryCategory;", "category", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItinerarySummaryFragmentFactoryImpl implements ItinerarySummaryFragmentFactory {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ItinerarySummaryFragmentFactoryImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SummaryCategory.values().length];
            try {
                iArr[SummaryCategory.COD_CASH_ON_HAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SummaryCategory.COD_CASH_ON_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SummaryCategory.COD_UPCOMING_TRANSACTIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ItinerarySummaryFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.ItinerarySummaryFragmentFactory
    public Fragment createFragmentForCategory(SummaryCategory summaryCategory, String category) {
        Intrinsics.checkNotNullParameter(summaryCategory, "summaryCategory");
        Intrinsics.checkNotNullParameter(category, "category");
        int i2 = WhenMappings.$EnumSwitchMapping$0[summaryCategory.ordinal()];
        if (i2 == 1) {
            CodTransactionListFragment codTransactionListFragmentNewInstance = CodTransactionListFragment.newInstance(TransactionType.CASH_ON_HAND);
            Intrinsics.checkNotNullExpressionValue(codTransactionListFragmentNewInstance, "newInstance(...)");
            return codTransactionListFragmentNewInstance;
        }
        if (i2 == 2) {
            CodTransactionListFragment codTransactionListFragmentNewInstance2 = CodTransactionListFragment.newInstance(TransactionType.CASH_ON_CARD);
            Intrinsics.checkNotNullExpressionValue(codTransactionListFragmentNewInstance2, "newInstance(...)");
            return codTransactionListFragmentNewInstance2;
        }
        if (i2 != 3) {
            ItinerarySummaryListFragment itinerarySummaryListFragmentNewInstance = ItinerarySummaryListFragment.newInstance(category);
            Intrinsics.checkNotNullExpressionValue(itinerarySummaryListFragmentNewInstance, "newInstance(...)");
            return itinerarySummaryListFragmentNewInstance;
        }
        CodTransactionListFragment codTransactionListFragmentNewInstance3 = CodTransactionListFragment.newInstance(TransactionType.UPCOMING);
        Intrinsics.checkNotNullExpressionValue(codTransactionListFragmentNewInstance3, "newInstance(...)");
        return codTransactionListFragmentNewInstance3;
    }
}
