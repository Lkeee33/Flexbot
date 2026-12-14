package io.rsocket.kotlin.metadata.security;

import androidx.room.FtsOptions;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WellKnowAuthType.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u0003:\u0001\u0010B\u0017\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lio/rsocket/kotlin/metadata/security/WellKnowAuthType;", "", "Lio/rsocket/kotlin/metadata/security/AuthTypeWithName;", "Lio/rsocket/kotlin/metadata/security/AuthTypeWithId;", "text", "", "identifier", "", "(Ljava/lang/String;ILjava/lang/String;B)V", "getIdentifier", "()B", "getText", "()Ljava/lang/String;", "toString", "Simple", "Bearer", "Companion", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum WellKnowAuthType implements AuthTypeWithName, AuthTypeWithId {
    Simple(FtsOptions.TOKENIZER_SIMPLE, (byte) 0),
    Bearer("bearer", (byte) 1);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final WellKnowAuthType[] byIdentifier = new WellKnowAuthType[128];
    private static final Map<String, WellKnowAuthType> byName = new HashMap(128);
    private final byte identifier;
    private final String text;

    /* JADX INFO: compiled from: WellKnowAuthType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/rsocket/kotlin/metadata/security/WellKnowAuthType$Companion;", "", "<init>", "()V", "", "Lio/rsocket/kotlin/metadata/security/WellKnowAuthType;", "byIdentifier", "[Lio/rsocket/kotlin/metadata/security/WellKnowAuthType;", "", "", "byName", "Ljava/util/Map;", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        int i2 = 0;
        INSTANCE = new Companion(i2);
        WellKnowAuthType[] wellKnowAuthTypeArrValues = values();
        int length = wellKnowAuthTypeArrValues.length;
        while (i2 < length) {
            WellKnowAuthType wellKnowAuthType = wellKnowAuthTypeArrValues[i2];
            byIdentifier[wellKnowAuthType.getIdentifier()] = wellKnowAuthType;
            byName.put(wellKnowAuthType.getText(), wellKnowAuthType);
            i2++;
        }
    }

    WellKnowAuthType(String str, byte b2) {
        this.text = str;
        this.identifier = b2;
    }

    @Override // io.rsocket.kotlin.metadata.security.AuthTypeWithId
    public byte getIdentifier() {
        return this.identifier;
    }

    @Override // io.rsocket.kotlin.metadata.security.AuthTypeWithName
    public String getText() {
        return this.text;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getText();
    }
}
