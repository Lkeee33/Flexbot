package com.amazon.lastmile.incidentreport.models;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import r.U0$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: IncidentReportModels.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/GetIncidentPhotoUploadUrlsResponse;", "", "photoResults", "", "Lcom/amazon/lastmile/incidentreport/models/PhotoResult;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPhotoResults", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$incident_service_client_public_release", "$serializer", "Companion", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetIncidentPhotoUploadUrlsResponse {
    private final List<PhotoResult> photoResults;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new U0$$ExternalSyntheticLambda0(3))};

    /* JADX INFO: compiled from: IncidentReportModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/GetIncidentPhotoUploadUrlsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/incidentreport/models/GetIncidentPhotoUploadUrlsResponse;", "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<GetIncidentPhotoUploadUrlsResponse> serializer() {
            return GetIncidentPhotoUploadUrlsResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetIncidentPhotoUploadUrlsResponse(int i2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i2 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 1, GetIncidentPhotoUploadUrlsResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.photoResults = list;
    }

    public GetIncidentPhotoUploadUrlsResponse(List<PhotoResult> photoResults) {
        Intrinsics.checkNotNullParameter(photoResults, "photoResults");
        this.photoResults = photoResults;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PhotoResult$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetIncidentPhotoUploadUrlsResponse copy$default(GetIncidentPhotoUploadUrlsResponse getIncidentPhotoUploadUrlsResponse, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = getIncidentPhotoUploadUrlsResponse.photoResults;
        }
        return getIncidentPhotoUploadUrlsResponse.copy(list);
    }

    public final List<PhotoResult> component1() {
        return this.photoResults;
    }

    public final GetIncidentPhotoUploadUrlsResponse copy(List<PhotoResult> photoResults) {
        Intrinsics.checkNotNullParameter(photoResults, "photoResults");
        return new GetIncidentPhotoUploadUrlsResponse(photoResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetIncidentPhotoUploadUrlsResponse) && Intrinsics.areEqual(this.photoResults, ((GetIncidentPhotoUploadUrlsResponse) other).photoResults);
    }

    public final List<PhotoResult> getPhotoResults() {
        return this.photoResults;
    }

    public int hashCode() {
        return this.photoResults.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("GetIncidentPhotoUploadUrlsResponse(photoResults=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photoResults);
    }
}
