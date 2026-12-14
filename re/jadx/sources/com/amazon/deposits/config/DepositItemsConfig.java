package com.amazon.deposits.config;

import com.amazon.deposits.model.IDepositItem;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemsConfig.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/deposits/config/DepositItemsConfig;", "Lcom/amazon/deposits/config/IDepositItemsConfig;", "items", "", "Lcom/amazon/deposits/model/IDepositItem;", "version", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "depositItems", "getDepositItems", "()Ljava/util/List;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositItemsConfig implements IDepositItemsConfig {
    private final List<IDepositItem> depositItems;
    private final String version;

    public DepositItemsConfig(List<? extends IDepositItem> items, String version) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(version, "version");
        this.version = version;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) items);
        Intrinsics.checkNotNullExpressionValue(immutableListCopyOf, "copyOf(...)");
        this.depositItems = immutableListCopyOf;
    }

    @Override // com.amazon.deposits.config.IDepositItemsConfig
    public List<IDepositItem> getDepositItems() {
        return this.depositItems;
    }

    @Override // com.amazon.deposits.config.IVersionable
    public String getVersion() {
        return this.version;
    }
}
