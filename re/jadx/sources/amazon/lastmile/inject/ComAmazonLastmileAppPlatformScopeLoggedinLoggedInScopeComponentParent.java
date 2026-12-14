package amazon.lastmile.inject;

import com.amazon.lastmile.app.platform.scope.loggedin.LoggedInScopeComponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComAmazonLastmileAppPlatformScopeLoggedinLoggedInScopeComponentParent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0001H\u0017¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lamazon/lastmile/inject/ComAmazonLastmileAppPlatformScopeLoggedinLoggedInScopeComponentParent;", "Lcom/amazon/lastmile/app/platform/scope/loggedin/LoggedInScopeComponent$Parent;", "provideLoggedInScopeComponentParent", "kotlin-inject-extensions-last-mile-scopes-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ComAmazonLastmileAppPlatformScopeLoggedinLoggedInScopeComponentParent extends LoggedInScopeComponent.Parent {
    default LoggedInScopeComponent.Parent provideLoggedInScopeComponentParent() {
        return this;
    }
}
