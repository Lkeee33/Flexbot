package com.amazon.accesspointdxcore.modules.odin.modulemanager.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class ModuleIdentifier {
    private final String moduleId;
    private final String sessionId;

    public static class ModuleIdentifierBuilder {
        private String moduleId;
        private String sessionId;

        public ModuleIdentifier build() {
            return new ModuleIdentifier(this.moduleId, this.sessionId);
        }

        public ModuleIdentifierBuilder moduleId(String str) {
            if (str == null) {
                throw new NullPointerException("moduleId is marked non-null but is null");
            }
            this.moduleId = str;
            return this;
        }

        public ModuleIdentifierBuilder sessionId(String str) {
            if (str == null) {
                throw new NullPointerException("sessionId is marked non-null but is null");
            }
            this.sessionId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ModuleIdentifier.ModuleIdentifierBuilder(moduleId=");
            sb.append(this.moduleId);
            sb.append(", sessionId=");
            return G$$ExternalSyntheticOutline0.m(sb, this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public ModuleIdentifier(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("moduleId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("sessionId is marked non-null but is null");
        }
        this.moduleId = str;
        this.sessionId = str2;
    }

    public static ModuleIdentifierBuilder builder() {
        return new ModuleIdentifierBuilder();
    }

    public String getModuleId() {
        return this.moduleId;
    }

    public String getSessionId() {
        return this.sessionId;
    }
}
