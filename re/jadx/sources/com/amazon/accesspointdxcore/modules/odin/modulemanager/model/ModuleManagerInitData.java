package com.amazon.accesspointdxcore.modules.odin.modulemanager.model;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.lockerinteraction.model.checkin.Command;
import com.amazon.camel.droid.communication.model.ConnectionInfo;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public class ModuleManagerInitData {
    private final Map<ModuleIdentifier, ConnectionInfo> moduleIdToConnectionInfo;
    private final Map<String, Integer> moduleIdToDiscoveryTimeout;
    private final Map<String, Command> moduleToExtendTimeoutCommand;
    private final Map<String, Command> moduleToGetSlotsStatusCommand;
    private final Map<String, Command> moduleToOpenEmptyCommand;
    private final Map<String, Command> moduleToOpenOccupiedCommand;

    public static class ModuleManagerInitDataBuilder {
        private Map<ModuleIdentifier, ConnectionInfo> moduleIdToConnectionInfo;
        private Map<String, Integer> moduleIdToDiscoveryTimeout;
        private Map<String, Command> moduleToExtendTimeoutCommand;
        private Map<String, Command> moduleToGetSlotsStatusCommand;
        private Map<String, Command> moduleToOpenEmptyCommand;
        private Map<String, Command> moduleToOpenOccupiedCommand;

        public ModuleManagerInitData build() {
            return new ModuleManagerInitData(this.moduleIdToConnectionInfo, this.moduleToOpenEmptyCommand, this.moduleToExtendTimeoutCommand, this.moduleToOpenOccupiedCommand, this.moduleIdToDiscoveryTimeout, this.moduleToGetSlotsStatusCommand);
        }

        public ModuleManagerInitDataBuilder moduleIdToConnectionInfo(Map<ModuleIdentifier, ConnectionInfo> map) {
            if (map == null) {
                throw new NullPointerException("moduleIdToConnectionInfo is marked non-null but is null");
            }
            this.moduleIdToConnectionInfo = map;
            return this;
        }

        public ModuleManagerInitDataBuilder moduleIdToDiscoveryTimeout(Map<String, Integer> map) {
            if (map == null) {
                throw new NullPointerException("moduleIdToDiscoveryTimeout is marked non-null but is null");
            }
            this.moduleIdToDiscoveryTimeout = map;
            return this;
        }

        public ModuleManagerInitDataBuilder moduleToExtendTimeoutCommand(Map<String, Command> map) {
            this.moduleToExtendTimeoutCommand = map;
            return this;
        }

        public ModuleManagerInitDataBuilder moduleToGetSlotsStatusCommand(Map<String, Command> map) {
            this.moduleToGetSlotsStatusCommand = map;
            return this;
        }

        public ModuleManagerInitDataBuilder moduleToOpenEmptyCommand(Map<String, Command> map) {
            this.moduleToOpenEmptyCommand = map;
            return this;
        }

        public ModuleManagerInitDataBuilder moduleToOpenOccupiedCommand(Map<String, Command> map) {
            this.moduleToOpenOccupiedCommand = map;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ModuleManagerInitData.ModuleManagerInitDataBuilder(moduleIdToConnectionInfo=");
            sb.append(this.moduleIdToConnectionInfo);
            sb.append(", moduleToOpenEmptyCommand=");
            sb.append(this.moduleToOpenEmptyCommand);
            sb.append(", moduleToExtendTimeoutCommand=");
            sb.append(this.moduleToExtendTimeoutCommand);
            sb.append(", moduleToOpenOccupiedCommand=");
            sb.append(this.moduleToOpenOccupiedCommand);
            sb.append(", moduleIdToDiscoveryTimeout=");
            sb.append(this.moduleIdToDiscoveryTimeout);
            sb.append(", moduleToGetSlotsStatusCommand=");
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.moduleToGetSlotsStatusCommand, sb);
        }
    }

    public ModuleManagerInitData(Map<ModuleIdentifier, ConnectionInfo> map, Map<String, Command> map2, Map<String, Command> map3, Map<String, Command> map4, Map<String, Integer> map5, Map<String, Command> map6) {
        if (map == null) {
            throw new NullPointerException("moduleIdToConnectionInfo is marked non-null but is null");
        }
        if (map5 == null) {
            throw new NullPointerException("moduleIdToDiscoveryTimeout is marked non-null but is null");
        }
        this.moduleIdToConnectionInfo = map;
        this.moduleToOpenEmptyCommand = map2;
        this.moduleToExtendTimeoutCommand = map3;
        this.moduleToOpenOccupiedCommand = map4;
        this.moduleIdToDiscoveryTimeout = map5;
        this.moduleToGetSlotsStatusCommand = map6;
    }

    public static ModuleManagerInitDataBuilder builder() {
        return new ModuleManagerInitDataBuilder();
    }

    public Map<ModuleIdentifier, ConnectionInfo> getModuleIdToConnectionInfo() {
        return this.moduleIdToConnectionInfo;
    }

    public Map<String, Integer> getModuleIdToDiscoveryTimeout() {
        return this.moduleIdToDiscoveryTimeout;
    }

    public Map<String, Command> getModuleToExtendTimeoutCommand() {
        return this.moduleToExtendTimeoutCommand;
    }

    public Map<String, Command> getModuleToGetSlotsStatusCommand() {
        return this.moduleToGetSlotsStatusCommand;
    }

    public Map<String, Command> getModuleToOpenEmptyCommand() {
        return this.moduleToOpenEmptyCommand;
    }

    public Map<String, Command> getModuleToOpenOccupiedCommand() {
        return this.moduleToOpenOccupiedCommand;
    }
}
