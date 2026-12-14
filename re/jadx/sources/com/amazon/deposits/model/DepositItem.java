package com.amazon.deposits.model;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItem.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\u001bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010'\u001a\b\u0012\u0004\u0012\u00020(0\"X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&¨\u0006+"}, d2 = {"Lcom/amazon/deposits/model/DepositItem;", "Lcom/amazon/deposits/model/IDepositItem;", "id", "", "name", "category", "Lcom/amazon/deposits/model/DepositItemCategory;", "refundAmount", "Lcom/amazon/deposits/model/MonetaryAmount;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/deposits/model/DepositItemCategory;Lcom/amazon/deposits/model/MonetaryAmount;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "setName", "getCategory", "()Lcom/amazon/deposits/model/DepositItemCategory;", "getRefundAmount", "()Lcom/amazon/deposits/model/MonetaryAmount;", "setRefundAmount", "(Lcom/amazon/deposits/model/MonetaryAmount;)V", MetricsConstants.DESCRIPTION, "getDescription", "setDescription", "additionalAttributes", "", "", "getAdditionalAttributes", "()Ljava/util/Map;", "setAdditionalAttributes", "(Ljava/util/Map;)V", "barCodes", "", "getBarCodes", "()Ljava/util/Set;", "setBarCodes", "(Ljava/util/Set;)V", "imageUris", "Ljava/net/URI;", "getImageUris", "setImageUris", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositItem implements IDepositItem {
    private Map<String, Object> additionalAttributes;
    private Set<String> barCodes;
    private final DepositItemCategory category;
    private String description;
    private String id;
    private Set<URI> imageUris;
    private String name;
    private MonetaryAmount refundAmount;

    public DepositItem(String id, String name, DepositItemCategory category, MonetaryAmount refundAmount) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(refundAmount, "refundAmount");
        this.id = id;
        this.name = name;
        this.category = category;
        this.refundAmount = refundAmount;
        this.additionalAttributes = new LinkedHashMap();
        this.barCodes = new LinkedHashSet();
        this.imageUris = new LinkedHashSet();
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public Map<String, Object> getAdditionalAttributes() {
        return this.additionalAttributes;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public Set<String> getBarCodes() {
        return this.barCodes;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public DepositItemCategory getCategory() {
        return this.category;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public String getDescription() {
        return this.description;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public Set<URI> getImageUris() {
        return this.imageUris;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public String getName() {
        return this.name;
    }

    @Override // com.amazon.deposits.model.IDepositItem
    public MonetaryAmount getRefundAmount() {
        return this.refundAmount;
    }

    public void setAdditionalAttributes(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.additionalAttributes = map;
    }

    public void setBarCodes(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.barCodes = set;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public void setImageUris(Set<URI> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.imageUris = set;
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public void setRefundAmount(MonetaryAmount monetaryAmount) {
        Intrinsics.checkNotNullParameter(monetaryAmount, "<set-?>");
        this.refundAmount = monetaryAmount;
    }
}
