package com.amazon.rabbit.lmp.earnings.data;

import com.amazon.rabbit.android.data.provider.AbstractDataProvider;
import com.amazon.rabbit.android.data.provider.DataLoadException;
import com.amazon.rabbit.android.data.provider.DataProvider;
import com.amazon.rabbit.android.data.provider.RetryDataProvider;
import com.amazon.rabbit.lmp.earnings.executors.EVThreadExecutors;
import com.amazon.rabbit.lmp.earnings.gateway.SimpsonConfigGateway;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.SimpsonConfigRequestInternal;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpsonConfigDataProviderFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0002\u000b\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/data/SimpsonConfigDataProviderFactory;", "", "configGateway", "Lcom/amazon/rabbit/lmp/earnings/gateway/SimpsonConfigGateway;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/gateway/SimpsonConfigGateway;)V", "createRetryableDataProvider", "Lcom/amazon/rabbit/android/data/provider/DataProvider;", "", "request", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "SimpsonConfigDataProvider", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimpsonConfigDataProviderFactory {
    private static final int MAX_RETRIES = 0;
    private final SimpsonConfigGateway configGateway;

    /* JADX INFO: compiled from: SimpsonConfigDataProviderFactory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/data/SimpsonConfigDataProviderFactory$SimpsonConfigDataProvider;", "Lcom/amazon/rabbit/android/data/provider/AbstractDataProvider;", "", "request", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/data/SimpsonConfigDataProviderFactory;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;)V", "loadData", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class SimpsonConfigDataProvider extends AbstractDataProvider<String> {
        private final SimpsonConfigRequestInternal request;
        final /* synthetic */ SimpsonConfigDataProviderFactory this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpsonConfigDataProvider(SimpsonConfigDataProviderFactory simpsonConfigDataProviderFactory, SimpsonConfigRequestInternal request) {
            super(EVThreadExecutors.INSTANCE.getCachedExecutor());
            Intrinsics.checkNotNullParameter(request, "request");
            this.this$0 = simpsonConfigDataProviderFactory;
            this.request = request;
        }

        @Override // com.amazon.rabbit.android.data.provider.AbstractDataProvider
        public String loadData() throws DataLoadException {
            try {
                return this.this$0.configGateway.getConfig(this.request.getTenantId(), this.request.getFunctionality(), this.request.getModule(), this.request.getAttribute(), this.request.getEffectiveTime(), this.request.getAdditionalLookupKeys());
            } catch (Exception e2) {
                throw new DataLoadException(e2);
            }
        }
    }

    @Inject
    public SimpsonConfigDataProviderFactory(SimpsonConfigGateway configGateway) {
        Intrinsics.checkNotNullParameter(configGateway, "configGateway");
        this.configGateway = configGateway;
    }

    public final DataProvider<String> createRetryableDataProvider(SimpsonConfigRequestInternal request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RetryDataProvider(new SimpsonConfigDataProvider(this, request), 0);
    }
}
