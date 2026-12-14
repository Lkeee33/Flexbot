package com.amazon.flex.scheduling.network.endpoint;

import androidx.compose.runtime.internal.StabilityInferred;
import e.w0$$ExternalSyntheticLambda4;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegionalUrlProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/network/endpoint/RegionalUrlProviderImpl;", "Lcom/amazon/flex/scheduling/network/endpoint/RegionalUrlProvider;", "providerAttributes", "Lcom/amazon/flex/scheduling/network/endpoint/FlexProviderAttributes;", "<init>", "(Lcom/amazon/flex/scheduling/network/endpoint/FlexProviderAttributes;)V", "currentZone", "Lcom/amazon/flex/scheduling/network/endpoint/Zone;", "getCurrentZone", "()Lcom/amazon/flex/scheduling/network/endpoint/Zone;", "currentZone$delegate", "Lkotlin/Lazy;", "getZone", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RegionalUrlProviderImpl implements RegionalUrlProvider {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: currentZone$delegate, reason: from kotlin metadata */
    private final Lazy currentZone;
    private final FlexProviderAttributes providerAttributes;

    public RegionalUrlProviderImpl(FlexProviderAttributes providerAttributes) {
        Intrinsics.checkNotNullParameter(providerAttributes, "providerAttributes");
        this.providerAttributes = providerAttributes;
        this.currentZone = LazyKt.lazy(new w0$$ExternalSyntheticLambda4(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r1.equals("SG") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r1.equals("SA") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r1.equals("NL") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r1.equals("MX") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r1.equals("JP") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if (r1.equals("IT") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r1.equals(com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        if (r1.equals("IE") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r1.equals("GB") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        return com.amazon.flex.scheduling.network.endpoint.Zone.Europe.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r1.equals("FR") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009a, code lost:
    
        if (r1.equals("ES") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a3, code lost:
    
        if (r1.equals("EG") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
    
        if (r1.equals("DE") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b5, code lost:
    
        if (r1.equals("CA") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00be, code lost:
    
        if (r1.equals(com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline.BLE_READY) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c3, code lost:
    
        return com.amazon.flex.scheduling.network.endpoint.Zone.NorthAmerica.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r1.equals("BE") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d3, code lost:
    
        if (r1.equals("AU") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d8, code lost:
    
        return com.amazon.flex.scheduling.network.endpoint.Zone.FarEast.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00df, code lost:
    
        if (r1.equals("AE") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r1.equals("US") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e6, code lost:
    
        return com.amazon.flex.scheduling.network.endpoint.Zone.Europe.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (r1.equals("TR") == false) goto L70;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.amazon.flex.scheduling.network.endpoint.Zone getZone() {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.flex.scheduling.network.endpoint.RegionalUrlProviderImpl.getZone():com.amazon.flex.scheduling.network.endpoint.Zone");
    }

    @Override // com.amazon.flex.scheduling.network.endpoint.RegionalUrlProvider
    public Zone getCurrentZone() {
        return (Zone) this.currentZone.getValue();
    }
}
