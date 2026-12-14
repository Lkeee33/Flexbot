package aws.smithy.kotlin.runtime.http.auth;

import aws.smithy.kotlin.runtime.auth.AuthSchemeId;
import java.util.List;

/* JADX INFO: compiled from: HttpAuthConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpAuthConfig$Builder {
    List<AuthSchemeId> getAuthSchemePreference();

    void setAuthSchemePreference(List<AuthSchemeId> list);
}
