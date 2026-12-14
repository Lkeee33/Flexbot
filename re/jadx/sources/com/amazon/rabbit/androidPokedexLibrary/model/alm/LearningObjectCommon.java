package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.androidPokedexLibrary.model.alm.enums.LearningObjectType;
import kotlin.Metadata;

/* JADX INFO: compiled from: LearningObjectCommon.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningObjectCommon;", "", "id", "", "getId", "()Ljava/lang/String;", "learningObjectType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;", "getLearningObjectType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/enums/LearningObjectType;", "name", "getName", "imageUrl", "getImageUrl", "enrollment", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "getEnrollment", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Enrollment;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LearningObjectCommon {
    Enrollment getEnrollment();

    String getId();

    String getImageUrl();

    LearningObjectType getLearningObjectType();

    String getName();
}
