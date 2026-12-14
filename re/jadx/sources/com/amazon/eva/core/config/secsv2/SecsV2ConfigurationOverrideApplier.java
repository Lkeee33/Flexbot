package com.amazon.eva.core.config.secsv2;

import com.amazon.eva.core.config.secsv2.model.ConfigurationOverrides;
import com.amazon.eva.core.interfaces.ConfigurationOverrideApplier;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SecsV2ConfigurationOverrideApplier.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/config/secsv2/SecsV2ConfigurationOverrideApplier;", "", "applyOverrides", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent;", "overrides", "Lcom/amazon/eva/core/config/secsv2/model/ConfigurationOverrides;", "secs-v2-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecsV2ConfigurationOverrideApplier {
    Flow<ConfigurationOverrideApplier.ApplyEvent> applyOverrides(ConfigurationOverrides overrides);
}
