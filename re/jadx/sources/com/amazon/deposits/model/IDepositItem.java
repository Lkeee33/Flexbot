package com.amazon.deposits.model;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: IDepositItem.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/deposits/model/IDepositItem;", "", "id", "", "getId", "()Ljava/lang/String;", "name", "getName", MetricsConstants.DESCRIPTION, "getDescription", "category", "Lcom/amazon/deposits/model/DepositItemCategory;", "getCategory", "()Lcom/amazon/deposits/model/DepositItemCategory;", "refundAmount", "Lcom/amazon/deposits/model/MonetaryAmount;", "getRefundAmount", "()Lcom/amazon/deposits/model/MonetaryAmount;", "additionalAttributes", "", "getAdditionalAttributes", "()Ljava/util/Map;", "barCodes", "", "getBarCodes", "()Ljava/util/Set;", "imageUris", "Ljava/net/URI;", "getImageUris", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDepositItem {

    /* JADX INFO: compiled from: IDepositItem.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Map<String, Object> getAdditionalAttributes(IDepositItem iDepositItem) {
            return IDepositItem.super.getAdditionalAttributes();
        }

        @Deprecated
        public static Set<String> getBarCodes(IDepositItem iDepositItem) {
            return IDepositItem.super.getBarCodes();
        }

        @Deprecated
        public static Set<URI> getImageUris(IDepositItem iDepositItem) {
            return IDepositItem.super.getImageUris();
        }
    }

    default Map<String, Object> getAdditionalAttributes() {
        return MapsKt__MapsKt.emptyMap();
    }

    default Set<String> getBarCodes() {
        return SetsKt__SetsKt.emptySet();
    }

    DepositItemCategory getCategory();

    String getDescription();

    String getId();

    default Set<URI> getImageUris() {
        return SetsKt__SetsKt.emptySet();
    }

    String getName();

    MonetaryAmount getRefundAmount();
}
