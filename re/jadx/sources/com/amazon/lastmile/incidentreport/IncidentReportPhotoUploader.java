package com.amazon.lastmile.incidentreport;

import com.amazon.rabbit.geostudio.gateway.DsisMediaUploader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: IncidentReportPhotoUploader.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentReportPhotoUploader;", "", "uploadPhotos", "", DsisMediaUploader.KEY_INCIDENT_ID, "", DsisMediaUploader.KEY_OWNERSHIP_TOKEN, "photoIds", "", "Lkotlin/uuid/Uuid;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentReportPhotoUploader {
    Object uploadPhotos(String str, String str2, List<Uuid> list, Continuation<? super Unit> continuation);
}
