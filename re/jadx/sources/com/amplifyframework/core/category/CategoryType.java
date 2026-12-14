package com.amplifyframework.core.category;

import androidx.annotation.NonNull;
import com.amazon.rabbit.android.data.instructions.OffroadDocumentType;
import com.amazon.rabbit.android.scanner.scannerview.ScanConstantsKt;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;

/* JADX INFO: loaded from: classes18.dex */
public enum CategoryType {
    ANALYTICS("analytics"),
    API(ScanConstantsKt.CAMERA_API_PROPERTY),
    AUTH(RabbitGeoStudioLaunchContext.PARAM_AUTH),
    DATASTORE("dataStore"),
    HUB("hub"),
    LOGGING("logging"),
    NOTIFICATIONS(OffroadDocumentType.NOTIFICATIONS),
    PREDICTIONS("predictions"),
    STORAGE("storage"),
    GEO("geo");

    private final String configurationKey;

    CategoryType(String str) {
        this.configurationKey = str;
    }

    public String getConfigurationKey() {
        return this.configurationKey;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.configurationKey;
    }
}
