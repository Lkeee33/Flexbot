package com.withpersona.sdk2.inquiry.ui.network;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneTimeLinkCodeForPersonasRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0004\u0005\u0002¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest;", "", "Companion", "Meta", "TransitionParams", "NamedComponentParam", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OneTimeLinkCodeForPersonasRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final Meta meta;

    /* JADX INFO: compiled from: OneTimeLinkCodeForPersonasRequest.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest$Companion;", "", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static OneTimeLinkCodeForPersonasRequest create(Map componentParams) {
            Intrinsics.checkNotNullParameter(componentParams, "componentParams");
            ArrayList arrayList = new ArrayList(componentParams.size());
            for (Map.Entry entry : componentParams.entrySet()) {
                arrayList.add(new NamedComponentParam((String) entry.getKey(), (ComponentParam) entry.getValue()));
            }
            return new OneTimeLinkCodeForPersonasRequest(new Meta(new TransitionParams(arrayList)));
        }
    }

    /* JADX INFO: compiled from: OneTimeLinkCodeForPersonasRequest.kt */
    @JsonClass(generateAdapter = true)
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest$Meta;", "", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Meta {
        public final TransitionParams transitionParams;

        public Meta(TransitionParams transitionParams) {
            Intrinsics.checkNotNullParameter(transitionParams, "transitionParams");
            this.transitionParams = transitionParams;
        }
    }

    /* JADX INFO: compiled from: OneTimeLinkCodeForPersonasRequest.kt */
    @JsonClass(generateAdapter = true)
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest$NamedComponentParam;", "", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NamedComponentParam {
        public final String name;
        public final ComponentParam value;

        public NamedComponentParam(String name, ComponentParam value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.name = name;
            this.value = value;
        }

        public static NamedComponentParam copy$default(NamedComponentParam namedComponentParam, String name, ComponentParam value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                name = namedComponentParam.name;
            }
            if ((i2 & 2) != 0) {
                value = namedComponentParam.value;
            }
            namedComponentParam.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return new NamedComponentParam(name, value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NamedComponentParam)) {
                return false;
            }
            NamedComponentParam namedComponentParam = (NamedComponentParam) obj;
            return Intrinsics.areEqual(this.name, namedComponentParam.name) && Intrinsics.areEqual(this.value, namedComponentParam.value);
        }

        public final int hashCode() {
            return this.value.hashCode() + (this.name.hashCode() * 31);
        }

        public final String toString() {
            return "NamedComponentParam(name=" + this.name + ", value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OneTimeLinkCodeForPersonasRequest.kt */
    @JsonClass(generateAdapter = true)
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest$TransitionParams;", "", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TransitionParams {
        public final List<NamedComponentParam> componentData;

        public TransitionParams(List<NamedComponentParam> list) {
            this.componentData = list;
        }
    }

    public OneTimeLinkCodeForPersonasRequest(Meta meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.meta = meta;
    }
}
