package com.withpersona.sdk2.inquiry;

import com.withpersona.sdk2.inquiry.internal.InquiryArguments;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonaHostEndpoints.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"endpoints", "Lcom/withpersona/sdk2/inquiry/PersonaHostEndpoints;", "Lcom/withpersona/sdk2/inquiry/PersonaHost;", "getEndpoints", "(Lcom/withpersona/sdk2/inquiry/PersonaHost;)Lcom/withpersona/sdk2/inquiry/PersonaHostEndpoints;", "inquiry-dynamic-feature_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PersonaHostEndpointsKt {

    /* JADX INFO: compiled from: PersonaHostEndpoints.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PersonaHost.values().length];
            try {
                iArr[PersonaHost.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PersonaHost.FedRamp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final PersonaHostEndpoints getEndpoints(PersonaHost personaHost) {
        Intrinsics.checkNotNullParameter(personaHost, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[personaHost.ordinal()];
        if (i2 == 1) {
            return new PersonaHostEndpoints(InquiryArguments.DEFAULT_SERVER_ENDPOINT, InquiryArguments.DEFAULT_WEB_RTC_SERVER_ENDPOINT, InquiryArguments.DEFAULT_FALLBACK_MODE_SERVER_ENDPOINT, InquiryArguments.DEFAULT_TRACKING_EVENTS_SERVER_ENDPOINT);
        }
        if (i2 == 2) {
            return new PersonaHostEndpoints("https://app.withpersona.us", "https://webrtc-consumer.withpersona.us", "https://inquiry-fallback.withpersona.us", "https://tg.withpersona.us");
        }
        throw new NoWhenBranchMatchedException();
    }
}
