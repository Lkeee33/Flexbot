package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes18.dex */
public class SequenceDeliveryOperation extends SequenceOperation {
    private final String groupId;
    private final boolean isDiverted;
    private final String trId;

    public SequenceDeliveryOperation(String str, String str2, String str3, boolean z2) {
        super(str);
        this.trId = str2;
        this.groupId = str3;
        this.isDiverted = z2;
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public boolean canEqual(Object obj) {
        return obj instanceof SequenceDeliveryOperation;
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SequenceDeliveryOperation)) {
            return false;
        }
        SequenceDeliveryOperation sequenceDeliveryOperation = (SequenceDeliveryOperation) obj;
        if (!sequenceDeliveryOperation.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        String trId = getTrId();
        String trId2 = sequenceDeliveryOperation.getTrId();
        if (trId != null ? !trId.equals(trId2) : trId2 != null) {
            return false;
        }
        String groupId = getGroupId();
        String groupId2 = sequenceDeliveryOperation.getGroupId();
        if (groupId != null ? groupId.equals(groupId2) : groupId2 == null) {
            return getIsDiverted() == sequenceDeliveryOperation.getIsDiverted();
        }
        return false;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public boolean getIsDiverted() {
        return this.isDiverted;
    }

    public String getTrId() {
        return this.trId;
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public int hashCode() {
        int iHashCode = super.hashCode() + 59;
        String trId = getTrId();
        int iHashCode2 = (iHashCode * 59) + (trId == null ? 0 : trId.hashCode());
        String groupId = getGroupId();
        return (((iHashCode2 * 59) + (groupId != null ? groupId.hashCode() : 0)) * 59) + (getIsDiverted() ? 79 : 97);
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public String toString() {
        return "SequenceDeliveryOperation(super=" + super.toString() + ", trId=" + getTrId() + ", groupId=" + getGroupId() + ", isDiverted=" + getIsDiverted() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
