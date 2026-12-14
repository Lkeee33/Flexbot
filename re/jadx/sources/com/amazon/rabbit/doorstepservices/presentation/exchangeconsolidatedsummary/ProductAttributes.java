package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductAttributes;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BRAND", "MODEL", "VARIANT", "PRODUCT_CONDITION", "TYPE", "DISPLAY_TYPE", "PROCESSOR", "GENERATION", "SIZE", "CAPACITY", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ProductAttributes {
    BRAND("$BRAND_NAME"),
    MODEL("$MODEL"),
    VARIANT("$MEMORY_VARIANT"),
    PRODUCT_CONDITION("$PRODUCT_CONDITION"),
    TYPE("$TYPE"),
    DISPLAY_TYPE("$DISPLAY_TYPE"),
    PROCESSOR("$PROCESSOR"),
    GENERATION("$GENERATION"),
    SIZE("$SIZE"),
    CAPACITY("$CAPACITY");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    ProductAttributes(String str) {
        this.value = str;
    }

    public static EnumEntries<ProductAttributes> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
