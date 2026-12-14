package com.amazon.lastmile.incidentreport;

import com.amazon.rabbit.geostudio.gateway.DsisMediaUploader;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IncidentPhotoUploadService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentPhotoUploadService;", "", "uploadPhotos", "Lcom/amazon/lastmile/incidentreport/PhotoUploadResult;", DsisMediaUploader.KEY_INCIDENT_ID, "", DsisMediaUploader.KEY_OWNERSHIP_TOKEN, "photos", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentPhotoUploadService {
    Object uploadPhotos(String str, String str2, List<byte[]> list, Continuation<? super PhotoUploadResult> continuation);
}
