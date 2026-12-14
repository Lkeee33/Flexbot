package com.amazon.rabbit.android.polaroid.attributes;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoAttributeProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/polaroid/attributes/PhotoAttributeProvider;", "", "fetchUrlsForPhotos", "", "", "photoIds", "", "stopId", "RabbitAndroidPolaroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoAttributeProvider {
    Map<String, String> fetchUrlsForPhotos(Set<String> photoIds, String stopId);
}
