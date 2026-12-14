package aws.sdk.kotlin.runtime.auth.credentials.profile;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.auth.awscredentials.Credentials;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LeafProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider;", "", "<init>", "()V", "NamedSource", "AccessKey", "WebIdentityTokenRole", "LegacySso", "SsoSession", "Process", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider$AccessKey;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider$LegacySso;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider$NamedSource;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider$Process;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider$SsoSession;", "Laws/sdk/kotlin/runtime/auth/credentials/profile/LeafProvider$WebIdentityTokenRole;", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LeafProvider {

    /* JADX INFO: compiled from: LeafProvider.kt */
    public static final class AccessKey extends LeafProvider {
        public final Credentials credentials;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessKey(Credentials credentials) {
            super(0);
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            this.credentials = credentials;
        }

        public static AccessKey copy$default(AccessKey accessKey, Credentials credentials, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                credentials = accessKey.credentials;
            }
            accessKey.getClass();
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            return new AccessKey(credentials);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AccessKey) && Intrinsics.areEqual(this.credentials, ((AccessKey) obj).credentials);
        }

        public final int hashCode() {
            return this.credentials.hashCode();
        }

        public final String toString() {
            return "AccessKey(credentials=" + this.credentials + ')';
        }
    }

    /* JADX INFO: compiled from: LeafProvider.kt */
    public static final class LegacySso extends LeafProvider {
        public final String ssoAccountId;
        public final String ssoRegion;
        public final String ssoRoleName;
        public final String ssoStartUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LegacySso(String ssoStartUrl, String ssoRegion, String ssoAccountId, String ssoRoleName) {
            super(0);
            Intrinsics.checkNotNullParameter(ssoStartUrl, "ssoStartUrl");
            Intrinsics.checkNotNullParameter(ssoRegion, "ssoRegion");
            Intrinsics.checkNotNullParameter(ssoAccountId, "ssoAccountId");
            Intrinsics.checkNotNullParameter(ssoRoleName, "ssoRoleName");
            this.ssoStartUrl = ssoStartUrl;
            this.ssoRegion = ssoRegion;
            this.ssoAccountId = ssoAccountId;
            this.ssoRoleName = ssoRoleName;
        }

        public static LegacySso copy$default(LegacySso legacySso, String ssoStartUrl, String ssoRegion, String ssoAccountId, String ssoRoleName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                ssoStartUrl = legacySso.ssoStartUrl;
            }
            if ((i2 & 2) != 0) {
                ssoRegion = legacySso.ssoRegion;
            }
            if ((i2 & 4) != 0) {
                ssoAccountId = legacySso.ssoAccountId;
            }
            if ((i2 & 8) != 0) {
                ssoRoleName = legacySso.ssoRoleName;
            }
            legacySso.getClass();
            Intrinsics.checkNotNullParameter(ssoStartUrl, "ssoStartUrl");
            Intrinsics.checkNotNullParameter(ssoRegion, "ssoRegion");
            Intrinsics.checkNotNullParameter(ssoAccountId, "ssoAccountId");
            Intrinsics.checkNotNullParameter(ssoRoleName, "ssoRoleName");
            return new LegacySso(ssoStartUrl, ssoRegion, ssoAccountId, ssoRoleName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LegacySso)) {
                return false;
            }
            LegacySso legacySso = (LegacySso) obj;
            return Intrinsics.areEqual(this.ssoStartUrl, legacySso.ssoStartUrl) && Intrinsics.areEqual(this.ssoRegion, legacySso.ssoRegion) && Intrinsics.areEqual(this.ssoAccountId, legacySso.ssoAccountId) && Intrinsics.areEqual(this.ssoRoleName, legacySso.ssoRoleName);
        }

        public final int hashCode() {
            return this.ssoRoleName.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.ssoStartUrl.hashCode() * 31, 31, this.ssoRegion), 31, this.ssoAccountId);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LegacySso(ssoStartUrl=");
            sb.append(this.ssoStartUrl);
            sb.append(", ssoRegion=");
            sb.append(this.ssoRegion);
            sb.append(", ssoAccountId=");
            sb.append(this.ssoAccountId);
            sb.append(", ssoRoleName=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.ssoRoleName, sb);
        }
    }

    /* JADX INFO: compiled from: LeafProvider.kt */
    public static final class NamedSource extends LeafProvider {
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NamedSource(String name) {
            super(0);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static NamedSource copy$default(NamedSource namedSource, String name, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                name = namedSource.name;
            }
            namedSource.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            return new NamedSource(name);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NamedSource) && Intrinsics.areEqual(this.name, ((NamedSource) obj).name);
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.name, new StringBuilder("NamedSource(name="));
        }
    }

    /* JADX INFO: compiled from: LeafProvider.kt */
    public static final class Process extends LeafProvider {
        public final String command;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Process(String command) {
            super(0);
            Intrinsics.checkNotNullParameter(command, "command");
            this.command = command;
        }

        public static Process copy$default(Process process, String command, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                command = process.command;
            }
            process.getClass();
            Intrinsics.checkNotNullParameter(command, "command");
            return new Process(command);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Process) && Intrinsics.areEqual(this.command, ((Process) obj).command);
        }

        public final int hashCode() {
            return this.command.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.command, new StringBuilder("Process(command="));
        }
    }

    /* JADX INFO: compiled from: LeafProvider.kt */
    public static final class SsoSession extends LeafProvider {
        public final String ssoAccountId;
        public final String ssoRegion;
        public final String ssoRoleName;
        public final String ssoSessionName;
        public final String ssoStartUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SsoSession(String ssoSessionName, String ssoStartUrl, String ssoRegion, String ssoAccountId, String ssoRoleName) {
            super(0);
            Intrinsics.checkNotNullParameter(ssoSessionName, "ssoSessionName");
            Intrinsics.checkNotNullParameter(ssoStartUrl, "ssoStartUrl");
            Intrinsics.checkNotNullParameter(ssoRegion, "ssoRegion");
            Intrinsics.checkNotNullParameter(ssoAccountId, "ssoAccountId");
            Intrinsics.checkNotNullParameter(ssoRoleName, "ssoRoleName");
            this.ssoSessionName = ssoSessionName;
            this.ssoStartUrl = ssoStartUrl;
            this.ssoRegion = ssoRegion;
            this.ssoAccountId = ssoAccountId;
            this.ssoRoleName = ssoRoleName;
        }

        public static SsoSession copy$default(SsoSession ssoSession, String ssoSessionName, String ssoStartUrl, String ssoRegion, String ssoAccountId, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                ssoSessionName = ssoSession.ssoSessionName;
            }
            if ((i2 & 2) != 0) {
                ssoStartUrl = ssoSession.ssoStartUrl;
            }
            if ((i2 & 4) != 0) {
                ssoRegion = ssoSession.ssoRegion;
            }
            if ((i2 & 8) != 0) {
                ssoAccountId = ssoSession.ssoAccountId;
            }
            if ((i2 & 16) != 0) {
                str = ssoSession.ssoRoleName;
            }
            String ssoRoleName = str;
            ssoSession.getClass();
            Intrinsics.checkNotNullParameter(ssoSessionName, "ssoSessionName");
            Intrinsics.checkNotNullParameter(ssoStartUrl, "ssoStartUrl");
            Intrinsics.checkNotNullParameter(ssoRegion, "ssoRegion");
            Intrinsics.checkNotNullParameter(ssoAccountId, "ssoAccountId");
            Intrinsics.checkNotNullParameter(ssoRoleName, "ssoRoleName");
            String str2 = ssoRegion;
            return new SsoSession(ssoSessionName, ssoStartUrl, str2, ssoAccountId, ssoRoleName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SsoSession)) {
                return false;
            }
            SsoSession ssoSession = (SsoSession) obj;
            return Intrinsics.areEqual(this.ssoSessionName, ssoSession.ssoSessionName) && Intrinsics.areEqual(this.ssoStartUrl, ssoSession.ssoStartUrl) && Intrinsics.areEqual(this.ssoRegion, ssoSession.ssoRegion) && Intrinsics.areEqual(this.ssoAccountId, ssoSession.ssoAccountId) && Intrinsics.areEqual(this.ssoRoleName, ssoSession.ssoRoleName);
        }

        public final int hashCode() {
            return this.ssoRoleName.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.ssoSessionName.hashCode() * 31, 31, this.ssoStartUrl), 31, this.ssoRegion), 31, this.ssoAccountId);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SsoSession(ssoSessionName=");
            sb.append(this.ssoSessionName);
            sb.append(", ssoStartUrl=");
            sb.append(this.ssoStartUrl);
            sb.append(", ssoRegion=");
            sb.append(this.ssoRegion);
            sb.append(", ssoAccountId=");
            sb.append(this.ssoAccountId);
            sb.append(", ssoRoleName=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.ssoRoleName, sb);
        }
    }

    /* JADX INFO: compiled from: LeafProvider.kt */
    public static final class WebIdentityTokenRole extends LeafProvider {
        public final String roleArn;
        public final String sessionName;
        public final String webIdentityTokenFile;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebIdentityTokenRole(String roleArn, String webIdentityTokenFile, String str) {
            super(0);
            Intrinsics.checkNotNullParameter(roleArn, "roleArn");
            Intrinsics.checkNotNullParameter(webIdentityTokenFile, "webIdentityTokenFile");
            this.roleArn = roleArn;
            this.webIdentityTokenFile = webIdentityTokenFile;
            this.sessionName = str;
        }

        public static WebIdentityTokenRole copy$default(WebIdentityTokenRole webIdentityTokenRole, String roleArn, String webIdentityTokenFile, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                roleArn = webIdentityTokenRole.roleArn;
            }
            if ((i2 & 2) != 0) {
                webIdentityTokenFile = webIdentityTokenRole.webIdentityTokenFile;
            }
            if ((i2 & 4) != 0) {
                str = webIdentityTokenRole.sessionName;
            }
            webIdentityTokenRole.getClass();
            Intrinsics.checkNotNullParameter(roleArn, "roleArn");
            Intrinsics.checkNotNullParameter(webIdentityTokenFile, "webIdentityTokenFile");
            return new WebIdentityTokenRole(roleArn, webIdentityTokenFile, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WebIdentityTokenRole)) {
                return false;
            }
            WebIdentityTokenRole webIdentityTokenRole = (WebIdentityTokenRole) obj;
            return Intrinsics.areEqual(this.roleArn, webIdentityTokenRole.roleArn) && Intrinsics.areEqual(this.webIdentityTokenFile, webIdentityTokenRole.webIdentityTokenFile) && Intrinsics.areEqual(this.sessionName, webIdentityTokenRole.sessionName);
        }

        public final int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.roleArn.hashCode() * 31, 31, this.webIdentityTokenFile);
            String str = this.sessionName;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WebIdentityTokenRole(roleArn=");
            sb.append(this.roleArn);
            sb.append(", webIdentityTokenFile=");
            sb.append(this.webIdentityTokenFile);
            sb.append(", sessionName=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.sessionName, sb);
        }
    }

    private LeafProvider() {
    }

    public /* synthetic */ LeafProvider(int i2) {
        this();
    }
}
