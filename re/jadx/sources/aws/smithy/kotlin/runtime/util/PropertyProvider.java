package aws.smithy.kotlin.runtime.util;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: PropertyProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface PropertyProvider {
    LinkedHashMap getAllProperties();

    String getProperty(String str);
}
