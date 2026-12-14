package com.amazon.rabbit.android.onroad.presentation.renderablelistrendering;

import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.treeadapter.RenderingViewHolder;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupRowViewHolders.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0014J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/ShipperPackageInfoRowViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/ShipperPackageRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "shipperPackageBarcode", "Landroid/widget/TextView;", "shipperPackageIcon", "Landroid/widget/ImageView;", "doRender", "", "value", "getSpannableScannableId", "Landroid/text/SpannableString;", OptionalModuleUtils.BARCODE, "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShipperPackageInfoRowViewHolder extends RenderingViewHolder<ShipperPackageRow> {
    private final TextView shipperPackageBarcode;
    private final ImageView shipperPackageIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShipperPackageInfoRowViewHolder(View view) {
        super(ShipperPackageRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.shipper_package_barcode);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.shipperPackageBarcode = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.shipper_package_status_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.shipperPackageIcon = (ImageView) viewFindViewById2;
    }

    private final SpannableString getSpannableScannableId(ShipperPackageRow value, String barcode) {
        SpannableString spannableString = new SpannableString(barcode);
        if (value.getSearchResultIdentifier() == null) {
            spannableString.setSpan(new TextAppearanceSpan(this.shipperPackageBarcode.getContext(), R.style.Text_Dark_Headline_D), 0, barcode.length(), 17);
            return spannableString;
        }
        SearchResultIdentifier searchResultIdentifier = value.getSearchResultIdentifier();
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(this.shipperPackageBarcode.getContext(), R.style.Text_Dark_Headline_D_Grey);
        Intrinsics.checkNotNull(searchResultIdentifier);
        spannableString.setSpan(textAppearanceSpan, 0, searchResultIdentifier.getFilterMatchStartPosition(), 17);
        spannableString.setSpan(new TextAppearanceSpan(this.shipperPackageBarcode.getContext(), R.style.Text_Dark_Headline_D), searchResultIdentifier.getFilterMatchStartPosition(), searchResultIdentifier.getFilterLength() + searchResultIdentifier.getFilterMatchStartPosition(), 17);
        spannableString.setSpan(new UnderlineSpan(), searchResultIdentifier.getFilterMatchStartPosition(), searchResultIdentifier.getFilterLength() + searchResultIdentifier.getFilterMatchStartPosition(), 17);
        spannableString.setSpan(new TextAppearanceSpan(this.shipperPackageBarcode.getContext(), R.style.Text_Dark_Headline_D_Grey), searchResultIdentifier.getFilterLength() + searchResultIdentifier.getFilterMatchStartPosition(), barcode.length(), 17);
        return spannableString;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(ShipperPackageRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getPackageStatusIconRes() != null) {
            ImageView imageView = this.shipperPackageIcon;
            Integer packageStatusIconRes = value.getPackageStatusIconRes();
            Intrinsics.checkNotNull(packageStatusIconRes);
            imageView.setImageResource(packageStatusIconRes.intValue());
            this.shipperPackageIcon.setVisibility(0);
        }
        this.shipperPackageBarcode.setText(getSpannableScannableId(value, value.getPackageBarcodeToDisplay()), TextView.BufferType.SPANNABLE);
    }
}
