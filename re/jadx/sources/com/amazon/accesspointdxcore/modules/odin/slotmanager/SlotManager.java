package com.amazon.accesspointdxcore.modules.odin.slotmanager;

import com.amazon.accesspointdxcore.model.common.EncryptedSlotData;
import com.amazon.accesspointdxcore.model.common.Slot;
import com.amazon.accesspointdxcore.modules.odin.exceptions.MergeFailureException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.PersistenceException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.RecordNotFoundException;
import com.amazon.accesspointdxcore.modules.odin.sessionmanager.SessionManagerException;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public interface SlotManager {
    List<Slot> getAllSlots() throws SlotManagerException;

    List<Slot> getAvailableSlots() throws SlotManagerException;

    String getModuleIdForSlot(String str) throws RecordNotFoundException;

    Slot getSlotById(String str) throws RecordNotFoundException;

    String getSlotIdByLocalSlotIdAndModuleId(String str, String str2) throws RecordNotFoundException;

    void init(List<Slot> list) throws MergeFailureException, PersistenceException, SessionManagerException;

    void removeAllSlots() throws PersistenceException, SessionManagerException;

    void removeSlotsBeforeLastUpdatedTime(Long l2);

    void setEncryptedSlotData(String str, EncryptedSlotData encryptedSlotData) throws RecordNotFoundException, SlotManagerException, PersistenceException, SessionManagerException;

    void setSlotActive(String str, Boolean bool, String str2) throws SlotManagerException, RecordNotFoundException, PersistenceException, SessionManagerException;

    void setSlotOccupancy(String str, Boolean bool) throws SlotManagerException, RecordNotFoundException, PersistenceException, SessionManagerException;

    void setSlotUsable(String str, Boolean bool) throws RecordNotFoundException, SlotManagerException, PersistenceException, SessionManagerException;
}
