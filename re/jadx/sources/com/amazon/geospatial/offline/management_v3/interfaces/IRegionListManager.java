package com.amazon.geospatial.offline.management_v3.interfaces;

import com.amazon.geospatial.offline.management_v3.RegionDownloadMetadataV3;
import com.amazon.geospatial.offline.management_v3.RegionListManagerGuidanceResult;
import com.amazon.geospatial.offline.management_v3.RegionListManagerResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IRegionListManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/interfaces/IRegionListManager;", "", "getMergedRegionList", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeRegions", "", "clearOnFail", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearResumeRegions", "", "regionsToResume", "", "Lcom/amazon/geospatial/offline/management_v3/RegionDownloadMetadataV3;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendedRegions", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerGuidanceResult;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRegionListManager {

    /* JADX INFO: compiled from: IRegionListManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object clearResumeRegions$default(IRegionListManager iRegionListManager, List list, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearResumeRegions");
        }
        if ((i2 & 1) != 0) {
            list = null;
        }
        return iRegionListManager.clearResumeRegions(list, continuation);
    }

    static /* synthetic */ Object resumeRegions$default(IRegionListManager iRegionListManager, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeRegions");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return iRegionListManager.resumeRegions(z2, continuation);
    }

    Object clearResumeRegions(List<RegionDownloadMetadataV3> list, Continuation<? super Unit> continuation);

    Object getMergedRegionList(Continuation<? super RegionListManagerResult> continuation);

    Object getRecommendedRegions(Continuation<? super RegionListManagerGuidanceResult> continuation);

    Object resumeRegions(boolean z2, Continuation<? super Boolean> continuation);
}
