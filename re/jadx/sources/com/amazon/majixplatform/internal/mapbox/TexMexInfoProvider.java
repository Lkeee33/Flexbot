package com.amazon.majixplatform.internal.mapbox;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.texmexconfig.managers.Environment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: TexMexInfoProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/amazon/majixplatform/internal/mapbox/TexMexInfoProvider;", "Lcom/amazon/majixplatform/texmex/BaseTexMexInfoProvider;", "<init>", "()V", "environment", "Lcom/amazon/texmexconfig/managers/Environment;", "getEnvironment", "()Lcom/amazon/texmexconfig/managers/Environment;", "debugTreatments", "", "", "getDebugTreatments", "()Ljava/util/Map;", "debugData", "getDebugData", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TexMexInfoProvider extends BaseTexMexInfoProvider {
    @Override // com.amazon.majixplatform.texmex.BaseTexMexInfoProvider
    public Map<String, String> getDebugData() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.amazon.majixplatform.texmex.BaseTexMexInfoProvider
    public Map<String, String> getDebugTreatments() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.amazon.majixplatform.texmex.BaseTexMexInfoProvider
    public Environment getEnvironment() {
        return Environment.Prod;
    }
}
