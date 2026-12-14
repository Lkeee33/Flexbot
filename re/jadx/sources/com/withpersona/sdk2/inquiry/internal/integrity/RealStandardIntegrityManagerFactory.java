package com.withpersona.sdk2.inquiry.internal.integrity;

import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandardIntegrityManagerFactory.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/integrity/RealStandardIntegrityManagerFactory;", "Lcom/withpersona/sdk2/inquiry/internal/integrity/StandardIntegrityManagerFactory;", "<init>", "()V", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealStandardIntegrityManagerFactory implements StandardIntegrityManagerFactory {
    @Inject
    public RealStandardIntegrityManagerFactory() {
    }

    @Override // com.withpersona.sdk2.inquiry.internal.integrity.StandardIntegrityManagerFactory
    public final StandardIntegrityManager create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StandardIntegrityManager standardIntegrityManagerCreateStandard = IntegrityManagerFactory.createStandard(context);
        Intrinsics.checkNotNullExpressionValue(standardIntegrityManagerCreateStandard, "createStandard(...)");
        return standardIntegrityManagerCreateStandard;
    }
}
