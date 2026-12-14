package io.ktor.http;

import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: URLBuilder.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/URLBuilder;", "", "Companion", "ktor-http"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class URLBuilder {
    private static final Url originUrl;
    public String encodedFragment;
    public ParametersBuilder encodedParameters;
    public String encodedPassword;
    public List<String> encodedPathSegments;
    public String encodedUser;
    public String host;
    public UrlDecodedParametersBuilder parameters;
    public int port;
    public URLProtocol protocol;
    public boolean trailingQuery;

    static {
        Companion companion = new Companion(0);
        INSTANCE = companion;
        originUrl = URLUtilsKt.Url(URLBuilderJvmKt.getOrigin(companion));
    }

    public URLBuilder() {
        this(null);
    }

    public URLBuilder(Object obj) {
        URLProtocol.Companion.getClass();
        URLProtocol protocol = URLProtocol.HTTP;
        List pathSegments = CollectionsKt__CollectionsKt.emptyList();
        Parameters.Companion.getClass();
        Parameters parameters = Parameters.Companion.getEmpty();
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter("", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST);
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter("", TtidLifecycleHandler.COMPONENT_FRAGMENT);
        this.protocol = protocol;
        this.host = "";
        this.port = 0;
        this.trailingQuery = false;
        this.encodedUser = null;
        this.encodedPassword = null;
        this.encodedFragment = CodecsKt.encodeURLQueryComponent$default("", false, false, null, 7, null);
        List list = pathSegments;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLPathPart((String) it.next()));
        }
        this.encodedPathSegments = arrayList;
        ParametersBuilder parametersBuilderEncodeParameters = UrlDecodedParametersBuilderKt.encodeParameters(parameters);
        this.encodedParameters = parametersBuilderEncodeParameters;
        this.parameters = new UrlDecodedParametersBuilder(parametersBuilderEncodeParameters);
    }

    public final void applyOrigin() {
        if (this.host.length() <= 0 && !Intrinsics.areEqual(this.protocol.name, "file")) {
            Url url = originUrl;
            this.host = url.host;
            URLProtocol uRLProtocol = this.protocol;
            URLProtocol.Companion.getClass();
            if (Intrinsics.areEqual(uRLProtocol, URLProtocol.HTTP)) {
                this.protocol = url.protocol;
            }
            if (this.port == 0) {
                this.port = url.specifiedPort;
            }
        }
    }

    public final Url build() {
        applyOrigin();
        URLProtocol uRLProtocol = this.protocol;
        String str = this.host;
        int i2 = this.port;
        ArrayList pathSegments = getPathSegments();
        Parameters parametersDecodeParameters = UrlDecodedParametersBuilderKt.decodeParameters(this.parameters.encodedParametersBuilder);
        String strDecodeURLQueryComponent$default = CodecsKt.decodeURLQueryComponent$default(this.encodedFragment, 0, 0, false, null, 15, null);
        String str2 = this.encodedUser;
        String strDecodeURLPart$default = str2 != null ? CodecsKt.decodeURLPart$default(str2, 0, 0, null, 7, null) : null;
        String str3 = this.encodedPassword;
        String strDecodeURLPart$default2 = str3 != null ? CodecsKt.decodeURLPart$default(str3, 0, 0, null, 7, null) : null;
        boolean z2 = this.trailingQuery;
        applyOrigin();
        String string = ((StringBuilder) URLBuilderKt.appendTo(this, new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "appendTo(StringBuilder(256)).toString()");
        return new Url(uRLProtocol, str, i2, pathSegments, parametersDecodeParameters, strDecodeURLQueryComponent$default, strDecodeURLPart$default, strDecodeURLPart$default2, z2, string);
    }

    public final ArrayList getPathSegments() {
        List<String> list = this.encodedPathSegments;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.decodeURLPart$default((String) it.next(), 0, 0, null, 7, null));
        }
        return arrayList;
    }

    public final void setEncodedParameters(ParametersBuilder value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.encodedParameters = value;
        this.parameters = new UrlDecodedParametersBuilder(value);
    }

    public final void setEncodedPathSegments(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.encodedPathSegments = list;
    }

    public final void setHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setProtocol(URLProtocol uRLProtocol) {
        Intrinsics.checkNotNullParameter(uRLProtocol, "<set-?>");
        this.protocol = uRLProtocol;
    }

    public final String toString() {
        String string = ((StringBuilder) URLBuilderKt.appendTo(this, new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "appendTo(StringBuilder(256)).toString()");
        return string;
    }
}
