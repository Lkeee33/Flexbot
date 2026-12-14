package com.amazon.rabbit.android.data.securePhoto.dao;

import com.amazon.rabbit.android.data.securePhoto.model.SecurePhoto;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecurePhotoDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/securePhoto/dao/SecurePhotoDao;", "", "insertSecurePhoto", "", "securePhoto", "Lcom/amazon/rabbit/android/data/securePhoto/model/SecurePhoto;", "getSecurePhotoRecords", "", "deleteSecurePhotoRecord", "imageId", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecurePhotoDao {
    void deleteSecurePhotoRecord(String imageId);

    List<SecurePhoto> getSecurePhotoRecords();

    void insertSecurePhoto(SecurePhoto securePhoto);
}
