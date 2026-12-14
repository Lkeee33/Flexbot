package aws.sdk.kotlin.runtime.config.profile;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: AwsProfile.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class AwsProfileKt$getEnumOrNull$$inlined$let$lambda$1<T> implements Function1<T, CharSequence> {
    public static final AwsProfileKt$getEnumOrNull$$inlined$let$lambda$1 INSTANCE;

    static {
        Intrinsics.needClassReification();
        INSTANCE = new AwsProfileKt$getEnumOrNull$$inlined$let$lambda$1();
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Object obj) {
        Enum it = (Enum) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = it.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
