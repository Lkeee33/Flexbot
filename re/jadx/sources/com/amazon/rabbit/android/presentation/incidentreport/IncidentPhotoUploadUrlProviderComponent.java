package com.amazon.rabbit.android.presentation.incidentreport;

import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.lastmile.incidentreport.IncidentPhotoUploadUrlProvider;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import dagger.ObjectGraph;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentPhotoUploadUrlProviderComponent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/incidentreport/IncidentPhotoUploadUrlProviderComponent;", "", "provideIncidentPhotoUploadUrlProvider", "Lcom/amazon/lastmile/incidentreport/IncidentPhotoUploadUrlProvider;", "objectGraph", "Ldagger/ObjectGraph;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentPhotoUploadUrlProviderComponent {

    /* JADX INFO: compiled from: IncidentPhotoUploadUrlProviderComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static IncidentPhotoUploadUrlProvider provideIncidentPhotoUploadUrlProvider(IncidentPhotoUploadUrlProviderComponent incidentPhotoUploadUrlProviderComponent, ObjectGraph objectGraph) {
            Intrinsics.checkNotNullParameter(objectGraph, "objectGraph");
            return IncidentPhotoUploadUrlProviderComponent.super.provideIncidentPhotoUploadUrlProvider(objectGraph);
        }
    }

    default IncidentPhotoUploadUrlProvider provideIncidentPhotoUploadUrlProvider(ObjectGraph objectGraph) {
        final RemoteConfigFacade remoteConfigFacade = (RemoteConfigFacade) ArraySet$$ExternalSyntheticOutline0.m(objectGraph, "objectGraph", RemoteConfigFacade.class, "get(...)");
        return new IncidentPhotoUploadUrlProvider() { // from class: com.amazon.rabbit.android.presentation.incidentreport.IncidentPhotoUploadUrlProviderComponent.provideIncidentPhotoUploadUrlProvider.1
            @Override // com.amazon.lastmile.incidentreport.IncidentPhotoUploadUrlProvider
            public String getUploadUrl() {
                return remoteConfigFacade.getString(RemoteFeature.INCIDENT_REPORTING_PHOTO_UPLOAD_URL);
            }
        };
    }
}
