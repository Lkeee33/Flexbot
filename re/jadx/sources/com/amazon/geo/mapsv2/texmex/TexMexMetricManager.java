package com.amazon.geo.mapsv2.texmex;

import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.texmexconfig.managers.MetricManager;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;

/* JADX INFO: compiled from: TexMexMetricManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/amazon/geo/mapsv2/texmex/TexMexMetricManager;", "Lcom/amazon/texmexconfig/managers/MetricManager;", "<init>", "()V", "recordMetric", "", "kingdom", "", "phylum", "clazz", "family", "genus", "value", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TexMexMetricManager implements MetricManager {
    @Override // com.amazon.texmexconfig.managers.MetricManager
    public void recordMetric(String kingdom, String phylum, String clazz, String family, String genus, int value) {
        MLog mLog = MLog.INSTANCE;
        String log_tag = PlatformExtensionsKt.getLOG_TAG(this);
        StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(kingdom, ", ", phylum, ", ", clazz);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", ", family, ", ", genus);
        MLog.i$default(mLog, log_tag, AesGcmProtoSerialization$$ExternalSyntheticLambda2.m(sbM, ", ", value, InstructionFileId.DOT), null, null, 12, null);
    }
}
