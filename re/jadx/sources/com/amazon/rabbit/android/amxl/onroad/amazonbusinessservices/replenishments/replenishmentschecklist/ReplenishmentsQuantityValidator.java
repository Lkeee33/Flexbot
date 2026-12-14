package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist;

import kotlin.Metadata;

/* JADX INFO: compiled from: ReplenishmentsChecklistContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH$R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsQuantityValidator;", "", "<init>", "()V", "nullMessage", "", "getNullMessage", "()Ljava/lang/String;", "validate", "quantity", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "checkQuantity", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReplenishmentsQuantityValidator {
    public abstract String checkQuantity(int quantity);

    public abstract String getNullMessage();

    public final String validate(Integer quantity) {
        return quantity == null ? getNullMessage() : checkQuantity(quantity.intValue());
    }
}
