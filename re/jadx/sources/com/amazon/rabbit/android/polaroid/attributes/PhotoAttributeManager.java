package com.amazon.rabbit.android.polaroid.attributes;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.data.model.GuidancePhotoAttribute;
import com.amazon.rabbit.android.data.model.GuidancePhotoInfo;
import com.amazon.rabbit.android.data.model.PhotoAttribute;
import com.amazon.rabbit.android.data.model.PhotoAttributeType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PhotoAttributeManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH&J6\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH&J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J6\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH&J \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0005H&J\"\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00152\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0005H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/polaroid/attributes/PhotoAttributeManager;", "", "fetchHighPriorityPhotos", "", "stopId", "", "addressId", "onDataAvailable", "Lkotlin/Function1;", "", "Lcom/amazon/rabbit/android/data/model/PhotoAttribute;", "fetchAllGuidancePhotos", "Lcom/amazon/rabbit/android/data/model/GuidancePhotoAttribute;", "fetchAllGuidanceAttributes", "Lcom/amazon/rabbit/android/data/model/GuidancePhotoInfo;", "fetchAllPhotos", "getHighPriorityPhotos", "isLHY", "", "getAllPhotos", "getAllPhotosGroupedByType", "", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "clearPhotos", "clearGuidancePhotos", AttestationMetricValue.FLOW_RESET, "getFilePath", "photoId", "RabbitAndroidPolaroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoAttributeManager {

    /* JADX INFO: compiled from: PhotoAttributeManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void fetchAllGuidancePhotos$default(PhotoAttributeManager photoAttributeManager, String str, String str2, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchAllGuidancePhotos");
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        photoAttributeManager.fetchAllGuidancePhotos(str, str2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void fetchAllPhotos$default(PhotoAttributeManager photoAttributeManager, String str, String str2, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchAllPhotos");
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        photoAttributeManager.fetchAllPhotos(str, str2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void fetchHighPriorityPhotos$default(PhotoAttributeManager photoAttributeManager, String str, String str2, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchHighPriorityPhotos");
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        photoAttributeManager.fetchHighPriorityPhotos(str, str2, function1);
    }

    static /* synthetic */ List getHighPriorityPhotos$default(PhotoAttributeManager photoAttributeManager, String str, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHighPriorityPhotos");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return photoAttributeManager.getHighPriorityPhotos(str, z2);
    }

    void clearGuidancePhotos(String stopId);

    void clearPhotos(String addressId);

    List<GuidancePhotoInfo> fetchAllGuidanceAttributes(String stopId);

    void fetchAllGuidancePhotos(String stopId, String addressId, Function1<? super List<GuidancePhotoAttribute>, Unit> onDataAvailable);

    void fetchAllPhotos(String stopId, String addressId, Function1<? super List<PhotoAttribute>, Unit> onDataAvailable);

    void fetchHighPriorityPhotos(String stopId, String addressId, Function1<? super List<PhotoAttribute>, Unit> onDataAvailable);

    List<PhotoAttribute> getAllPhotos(String addressId);

    Map<PhotoAttributeType, List<PhotoAttribute>> getAllPhotosGroupedByType(String addressId);

    String getFilePath(String photoId);

    List<PhotoAttribute> getHighPriorityPhotos(String addressId, boolean isLHY);

    void reset();
}
