package io.ktor.http;

import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpStatusCode.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HttpStatusCodeKt {
    public static final List<HttpStatusCode> allStatusCodes() {
        HttpStatusCode.Companion companion = HttpStatusCode.Companion;
        companion.getClass();
        HttpStatusCode httpStatusCode = HttpStatusCode.Continue;
        companion.getClass();
        HttpStatusCode httpStatusCode2 = HttpStatusCode.SwitchingProtocols;
        companion.getClass();
        HttpStatusCode httpStatusCode3 = HttpStatusCode.Processing;
        companion.getClass();
        HttpStatusCode httpStatusCode4 = HttpStatusCode.OK;
        companion.getClass();
        HttpStatusCode httpStatusCode5 = HttpStatusCode.Created;
        companion.getClass();
        HttpStatusCode httpStatusCode6 = HttpStatusCode.Accepted;
        companion.getClass();
        HttpStatusCode httpStatusCode7 = HttpStatusCode.NonAuthoritativeInformation;
        companion.getClass();
        HttpStatusCode httpStatusCode8 = HttpStatusCode.NoContent;
        companion.getClass();
        HttpStatusCode httpStatusCode9 = HttpStatusCode.ResetContent;
        companion.getClass();
        HttpStatusCode httpStatusCode10 = HttpStatusCode.PartialContent;
        companion.getClass();
        HttpStatusCode httpStatusCode11 = HttpStatusCode.MultiStatus;
        companion.getClass();
        HttpStatusCode httpStatusCode12 = HttpStatusCode.MultipleChoices;
        companion.getClass();
        HttpStatusCode httpStatusCode13 = HttpStatusCode.MovedPermanently;
        companion.getClass();
        HttpStatusCode httpStatusCode14 = HttpStatusCode.Found;
        companion.getClass();
        HttpStatusCode httpStatusCode15 = HttpStatusCode.SeeOther;
        companion.getClass();
        HttpStatusCode httpStatusCode16 = HttpStatusCode.NotModified;
        companion.getClass();
        HttpStatusCode httpStatusCode17 = HttpStatusCode.UseProxy;
        companion.getClass();
        HttpStatusCode httpStatusCode18 = HttpStatusCode.SwitchProxy;
        companion.getClass();
        HttpStatusCode httpStatusCode19 = HttpStatusCode.TemporaryRedirect;
        companion.getClass();
        HttpStatusCode httpStatusCode20 = HttpStatusCode.PermanentRedirect;
        companion.getClass();
        HttpStatusCode httpStatusCode21 = HttpStatusCode.BadRequest;
        companion.getClass();
        HttpStatusCode httpStatusCode22 = HttpStatusCode.Unauthorized;
        companion.getClass();
        HttpStatusCode httpStatusCode23 = HttpStatusCode.PaymentRequired;
        companion.getClass();
        HttpStatusCode httpStatusCode24 = HttpStatusCode.Forbidden;
        companion.getClass();
        HttpStatusCode httpStatusCode25 = HttpStatusCode.NotFound;
        companion.getClass();
        HttpStatusCode httpStatusCode26 = HttpStatusCode.MethodNotAllowed;
        companion.getClass();
        HttpStatusCode httpStatusCode27 = HttpStatusCode.NotAcceptable;
        companion.getClass();
        HttpStatusCode httpStatusCode28 = HttpStatusCode.ProxyAuthenticationRequired;
        companion.getClass();
        HttpStatusCode httpStatusCode29 = HttpStatusCode.RequestTimeout;
        companion.getClass();
        HttpStatusCode httpStatusCode30 = HttpStatusCode.Conflict;
        companion.getClass();
        HttpStatusCode httpStatusCode31 = HttpStatusCode.Gone;
        companion.getClass();
        HttpStatusCode httpStatusCode32 = HttpStatusCode.LengthRequired;
        companion.getClass();
        HttpStatusCode httpStatusCode33 = HttpStatusCode.PreconditionFailed;
        companion.getClass();
        HttpStatusCode httpStatusCode34 = HttpStatusCode.PayloadTooLarge;
        companion.getClass();
        HttpStatusCode httpStatusCode35 = HttpStatusCode.RequestURITooLong;
        companion.getClass();
        HttpStatusCode httpStatusCode36 = HttpStatusCode.UnsupportedMediaType;
        companion.getClass();
        HttpStatusCode httpStatusCode37 = HttpStatusCode.RequestedRangeNotSatisfiable;
        companion.getClass();
        HttpStatusCode httpStatusCode38 = HttpStatusCode.ExpectationFailed;
        companion.getClass();
        HttpStatusCode httpStatusCode39 = HttpStatusCode.UnprocessableEntity;
        companion.getClass();
        HttpStatusCode httpStatusCode40 = HttpStatusCode.Locked;
        companion.getClass();
        HttpStatusCode httpStatusCode41 = HttpStatusCode.FailedDependency;
        companion.getClass();
        HttpStatusCode httpStatusCode42 = HttpStatusCode.TooEarly;
        companion.getClass();
        HttpStatusCode httpStatusCode43 = HttpStatusCode.UpgradeRequired;
        companion.getClass();
        HttpStatusCode httpStatusCode44 = HttpStatusCode.TooManyRequests;
        companion.getClass();
        HttpStatusCode httpStatusCode45 = HttpStatusCode.RequestHeaderFieldTooLarge;
        companion.getClass();
        HttpStatusCode httpStatusCode46 = HttpStatusCode.InternalServerError;
        companion.getClass();
        HttpStatusCode httpStatusCode47 = HttpStatusCode.NotImplemented;
        companion.getClass();
        HttpStatusCode httpStatusCode48 = HttpStatusCode.BadGateway;
        companion.getClass();
        HttpStatusCode httpStatusCode49 = HttpStatusCode.ServiceUnavailable;
        companion.getClass();
        HttpStatusCode httpStatusCode50 = HttpStatusCode.GatewayTimeout;
        companion.getClass();
        HttpStatusCode httpStatusCode51 = HttpStatusCode.VersionNotSupported;
        companion.getClass();
        HttpStatusCode httpStatusCode52 = HttpStatusCode.VariantAlsoNegotiates;
        companion.getClass();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new HttpStatusCode[]{httpStatusCode, httpStatusCode2, httpStatusCode3, httpStatusCode4, httpStatusCode5, httpStatusCode6, httpStatusCode7, httpStatusCode8, httpStatusCode9, httpStatusCode10, httpStatusCode11, httpStatusCode12, httpStatusCode13, httpStatusCode14, httpStatusCode15, httpStatusCode16, httpStatusCode17, httpStatusCode18, httpStatusCode19, httpStatusCode20, httpStatusCode21, httpStatusCode22, httpStatusCode23, httpStatusCode24, httpStatusCode25, httpStatusCode26, httpStatusCode27, httpStatusCode28, httpStatusCode29, httpStatusCode30, httpStatusCode31, httpStatusCode32, httpStatusCode33, httpStatusCode34, httpStatusCode35, httpStatusCode36, httpStatusCode37, httpStatusCode38, httpStatusCode39, httpStatusCode40, httpStatusCode41, httpStatusCode42, httpStatusCode43, httpStatusCode44, httpStatusCode45, httpStatusCode46, httpStatusCode47, httpStatusCode48, httpStatusCode49, httpStatusCode50, httpStatusCode51, httpStatusCode52, HttpStatusCode.InsufficientStorage});
    }

    public static final HttpStatusCode getExceptionFailed(HttpStatusCode.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        companion.getClass();
        return HttpStatusCode.ExpectationFailed;
    }

    @Deprecated
    public static /* synthetic */ void getExceptionFailed$annotations(HttpStatusCode.Companion companion) {
    }

    public static final boolean isSuccess(HttpStatusCode httpStatusCode) {
        Intrinsics.checkNotNullParameter(httpStatusCode, "<this>");
        int i2 = httpStatusCode.value;
        return 200 <= i2 && i2 < 300;
    }
}
