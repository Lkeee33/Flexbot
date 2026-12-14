package com.amazon.accesspointdxcore.modules.odin.recommender.slotfilters;

import com.amazon.accesspointdxcore.modules.odin.model.Package;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public final class SlotFilterInput {
    private Long minRequiredDimId;
    private Package pkg;

    public static class SlotFilterInputBuilder {
        private Long minRequiredDimId;
        private Package pkg;

        public SlotFilterInput build() {
            return new SlotFilterInput(this.pkg, this.minRequiredDimId);
        }

        public SlotFilterInputBuilder minRequiredDimId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("minRequiredDimId is marked non-null but is null");
            }
            this.minRequiredDimId = l2;
            return this;
        }

        public SlotFilterInputBuilder pkg(Package r1) {
            if (r1 == null) {
                throw new NullPointerException("pkg is marked non-null but is null");
            }
            this.pkg = r1;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SlotFilterInput.SlotFilterInputBuilder(pkg=");
            sb.append(this.pkg);
            sb.append(", minRequiredDimId=");
            return j$a$$ExternalSyntheticOutline0.m(sb, this.minRequiredDimId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public SlotFilterInput(Package r1, Long l2) {
        if (r1 == null) {
            throw new NullPointerException("pkg is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("minRequiredDimId is marked non-null but is null");
        }
        this.pkg = r1;
        this.minRequiredDimId = l2;
    }

    public static SlotFilterInputBuilder builder() {
        return new SlotFilterInputBuilder();
    }

    public Long getMinRequiredDimId() {
        return this.minRequiredDimId;
    }

    public Package getPkg() {
        return this.pkg;
    }
}
