package aws.smithy.kotlin.runtime.config;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EnvironmentSetting.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class EnvironmentSettingKt$longEnvSetting$1 extends FunctionReferenceImpl implements Function1<String, Long> {
    public static final EnvironmentSettingKt$longEnvSetting$1 INSTANCE = new EnvironmentSettingKt$longEnvSetting$1();

    public EnvironmentSettingKt$longEnvSetting$1() {
        super(1, StringsKt.class, "toLong", "toLong(Ljava/lang/String;)J", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Long invoke(String str) {
        String p0 = str;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Long.valueOf(Long.parseLong(p0));
    }
}
