package com.amazon.rabbit.activityhub.rewards.marketplace.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rds.pillbadge.RDSPillBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsMarketplaceCategoryAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceCategoryViewHolder;", "", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "categoryName", "Landroid/widget/TextView;", "getCategoryName", "()Landroid/widget/TextView;", "categoryImage", "Landroid/widget/ImageView;", "getCategoryImage", "()Landroid/widget/ImageView;", "newCategoryBadge", "Lcom/amazon/rds/pillbadge/RDSPillBadge;", "getNewCategoryBadge", "()Lcom/amazon/rds/pillbadge/RDSPillBadge;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class RewardsMarketplaceCategoryViewHolder {
    private final ImageView categoryImage;
    private final TextView categoryName;
    private final RDSPillBadge newCategoryBadge;

    public RewardsMarketplaceCategoryViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.activityHubRewardsMarketplaceCategoryName);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.categoryName = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.activityHubRewardsMarketplaceCategoryImage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.categoryImage = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.activityHubRewardsMarketplaceNewCategory);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.newCategoryBadge = (RDSPillBadge) viewFindViewById3;
    }

    public final ImageView getCategoryImage() {
        return this.categoryImage;
    }

    public final TextView getCategoryName() {
        return this.categoryName;
    }

    public final RDSPillBadge getNewCategoryBadge() {
        return this.newCategoryBadge;
    }
}
