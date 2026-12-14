package com.withpersona.sdk2.inquiry.internal;

import com.amazon.majixplatform.featureflag.FeatureFlaggingImpl;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Environment.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/Environment;", "", "<init>", "(Ljava/lang/String;I)V", FeatureFlaggingImpl.PRODUCTION_ENVIRONMENT, EzeAPIConstants.KEY_APP_MODE_SANDBOX, "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum Environment {
    PRODUCTION,
    SANDBOX;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<Environment> getEntries() {
        return $ENTRIES;
    }
}
