package a;

import com.amazon.rabbit.android.log.RLog;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Predicate;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F$$ExternalSyntheticOutline1 implements Predicate, ObjectConstructor {
    public static int m(int i2, int i3, long j2) {
        return (Long.hashCode(j2) + i2) * i3;
    }

    public static void m(int i2, String str, String str2, Throwable th) {
        RLog.i(str2, str + i2, th);
    }

    @Override // com.facebook.common.internal.Predicate
    public boolean apply(Object obj) {
        return ImagePipeline.clearMemoryCaches$lambda$3((CacheKey) obj);
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newCollectionConstructor$12();
    }
}
