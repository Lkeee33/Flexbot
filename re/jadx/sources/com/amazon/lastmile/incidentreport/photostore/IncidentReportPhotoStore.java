package com.amazon.lastmile.incidentreport.photostore;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: IncidentReportPhotoStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0017\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0014R$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/photostore/IncidentReportPhotoStore;", "", "photoIdsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lkotlin/uuid/Uuid;", "getPhotoIdsFlow$annotations", "()V", "getPhotoIdsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "storePhoto", "photoData", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPhoto", "photoId", "(Lkotlin/uuid/Uuid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removePhoto", "", "getStoredPhotoIds", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhotoCount", "", "clearAll", "incident-report-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentReportPhotoStore {

    /* JADX INFO: compiled from: IncidentReportPhotoStore.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getPhotoIdsFlow$annotations() {
        }
    }

    Object clearAll(Continuation<? super Unit> continuation);

    Object fetchPhoto(Uuid uuid, Continuation<? super byte[]> continuation);

    Object getPhotoCount(Continuation<? super Integer> continuation);

    StateFlow<List<Uuid>> getPhotoIdsFlow();

    Object getStoredPhotoIds(Continuation<? super List<Uuid>> continuation);

    Object removePhoto(Uuid uuid, Continuation<? super Unit> continuation);

    Object storePhoto(byte[] bArr, Continuation<? super Uuid> continuation);
}
