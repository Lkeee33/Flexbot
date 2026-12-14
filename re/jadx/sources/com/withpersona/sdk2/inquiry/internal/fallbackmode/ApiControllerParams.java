package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import androidx.annotation.RawRes;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApiController.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ApiControllerParams {

    /* JADX INFO: compiled from: ApiController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/ApiControllerParams$Fallback;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/ApiControllerParams;", "<init>", "()V", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Fallback implements ApiControllerParams {
        public static final Fallback INSTANCE = new Fallback();

        private Fallback() {
        }
    }

    /* JADX INFO: compiled from: ApiController.kt */
    public static final class Offline implements ApiControllerParams {
        public final int staticTemplateResourceId;

        public Offline(@RawRes int i2) {
            this.staticTemplateResourceId = i2;
        }
    }
}
