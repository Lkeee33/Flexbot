package com.amazon.rabbit.lmp.earnings.data;

import com.amazon.rabbit.android.data.provider.DataProvider;
import com.amazon.rabbit.lmp.earnings.gateway.BelizeGateway;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.QCBlockEarningsInternal;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockDetailsDataProviderFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/data/BlockDetailsDataProviderFactory;", "", "belizeGateway", "Lcom/amazon/rabbit/lmp/earnings/gateway/BelizeGateway;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/gateway/BelizeGateway;)V", "createRetryableDataProvider", "Lcom/amazon/rabbit/android/data/provider/DataProvider;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/QCBlockEarningsInternal;", "blockId", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockDetailsDataProviderFactory {
    private final BelizeGateway belizeGateway;

    @Inject
    public BlockDetailsDataProviderFactory(BelizeGateway belizeGateway) {
        Intrinsics.checkNotNullParameter(belizeGateway, "belizeGateway");
        this.belizeGateway = belizeGateway;
    }

    public final DataProvider<QCBlockEarningsInternal> createRetryableDataProvider(String blockId) {
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        BlockDetailsDataProvider blockDetailsDataProvider = new BlockDetailsDataProvider(this.belizeGateway);
        blockDetailsDataProvider.setBlockId(blockId);
        return blockDetailsDataProvider;
    }
}
