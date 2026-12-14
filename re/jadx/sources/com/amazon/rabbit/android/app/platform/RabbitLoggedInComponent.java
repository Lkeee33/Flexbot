package com.amazon.rabbit.android.app.platform;

import com.amazon.lastmile.incidentreport.IncidentPhotoUploadService;
import kotlin.Metadata;
import software.amazon.app.platform.scope.coroutine.CoroutineScopeScoped;

/* JADX INFO: compiled from: RabbitLoggedInComponent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/RabbitLoggedInComponent;", "", "loggedInScopeCoroutineScope", "Lsoftware/amazon/app/platform/scope/coroutine/CoroutineScopeScoped;", "getLoggedInScopeCoroutineScope$annotations", "()V", "getLoggedInScopeCoroutineScope", "()Lsoftware/amazon/app/platform/scope/coroutine/CoroutineScopeScoped;", "incidentPhotoUploadService", "Lcom/amazon/lastmile/incidentreport/IncidentPhotoUploadService;", "getIncidentPhotoUploadService", "()Lcom/amazon/lastmile/incidentreport/IncidentPhotoUploadService;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitLoggedInComponent {

    /* JADX INFO: compiled from: RabbitLoggedInComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getLoggedInScopeCoroutineScope$annotations() {
        }
    }

    IncidentPhotoUploadService getIncidentPhotoUploadService();

    CoroutineScopeScoped getLoggedInScopeCoroutineScope();
}
