package com.amazon.weblab.mobile.repository;

import com.amazon.weblab.mobile.model.FlatBufferTreatmentAssignment;
import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.model.TreatmentAssignment;
import com.amazon.weblab.mobile.model.flatbuffer.Assignment;
import com.amazon.weblab.mobile.model.flatbuffer.Assignments;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.google.flatbuffers.FlatBufferBuilder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes18.dex */
public class FlatBufferStorage extends FileStorage {
    public FlatBufferStorage(String str, String str2) {
        super(str, str2);
    }

    private StorageEntity loadStorageEntityFromFlatBuffers() throws Throwable {
        FileChannel channel;
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.mFile, "r");
        try {
            channel = randomAccessFile.getChannel();
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) channel.size());
                channel.read(byteBufferAllocate);
                byteBufferAllocate.flip();
                Assignments rootAsAssignments = Assignments.getRootAsAssignments(byteBufferAllocate);
                HashMap map = new HashMap();
                for (int i2 = 0; i2 < rootAsAssignments.treatmentAssignmentsLength(); i2++) {
                    Assignment assignmentTreatmentAssignments = rootAsAssignments.treatmentAssignments(i2);
                    map.put(assignmentTreatmentAssignments.name(), new FlatBufferTreatmentAssignment(assignmentTreatmentAssignments));
                }
                StorageEntity storageEntity = new StorageEntity(rootAsAssignments.appVersion(), new SessionInfo(rootAsAssignments.sessionId(), rootAsAssignments.marketplaceId()), map);
                channel.close();
                randomAccessFile.close();
                return storageEntity;
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    channel.close();
                }
                randomAccessFile.close();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            channel = null;
        }
    }

    @Override // com.amazon.weblab.mobile.repository.FileStorage, com.amazon.weblab.mobile.repository.IStorage
    public /* bridge */ /* synthetic */ boolean hasBackup() {
        return super.hasBackup();
    }

    @Override // com.amazon.weblab.mobile.repository.FileStorage, com.amazon.weblab.mobile.repository.IStorage
    public StorageEntity readBackup() throws IOException, RuntimeException {
        if (!hasBackup()) {
            throw new IOException();
        }
        try {
            return loadStorageEntityFromFlatBuffers();
        } catch (IndexOutOfBoundsException unused) {
            throw new IOException("Error while reading data in flatbuffer format");
        }
    }

    @Override // com.amazon.weblab.mobile.repository.FileStorage, com.amazon.weblab.mobile.repository.IStorage
    public void writeBackup(StorageEntity storageEntity) throws IOException, RuntimeException {
        if (storageEntity == null) {
            throw new IllegalArgumentException("data can't be null");
        }
        FlatBufferBuilder flatBufferBuilder = new FlatBufferBuilder(0);
        int[] iArr = new int[storageEntity.getTreatments().size()];
        storageEntity.getTreatments().entrySet().iterator();
        int i2 = 0;
        for (TreatmentAssignment treatmentAssignment : storageEntity.getTreatments().values()) {
            int iCreateString = flatBufferBuilder.createString(treatmentAssignment.getWeblabName());
            int iCreateString2 = flatBufferBuilder.createString(treatmentAssignment.getVersion());
            int iCreateString3 = flatBufferBuilder.createString(treatmentAssignment.getTreatment());
            Assignment.startAssignment(flatBufferBuilder);
            Assignment.addName(flatBufferBuilder, iCreateString);
            Assignment.addVersion(flatBufferBuilder, iCreateString2);
            Assignment.addTreatment(flatBufferBuilder, iCreateString3);
            Assignment.addCacheInsertionSecs(flatBufferBuilder, treatmentAssignment.getKeepInCacheDateInMillis());
            Assignment.addCanTrigger(flatBufferBuilder, treatmentAssignment.canTrigger());
            Assignment.addSampleTrigger(flatBufferBuilder, true);
            Assignment.addIsLocked(flatBufferBuilder, treatmentAssignment.isLocked());
            iArr[i2] = Assignment.endAssignment(flatBufferBuilder);
            i2++;
        }
        flatBufferBuilder.finish(Assignments.createAssignments(flatBufferBuilder, flatBufferBuilder.createString(storageEntity.getApplicationVersion()), flatBufferBuilder.createString(storageEntity.getSessionInfo().getSessionId()), flatBufferBuilder.createString(storageEntity.getSessionInfo().getMarketplaceId()), Assignments.createTreatmentAssignmentsVector(flatBufferBuilder, iArr)), false);
        if (!flatBufferBuilder.finished) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
        ByteBuffer byteBuffer = flatBufferBuilder.bb;
        File file = new File(this.mDirectory, this.mFile.getName() + System.currentTimeMillis() + DefaultDiskStorage.FileType.TEMP);
        FileChannel channel = new FileOutputStream(file).getChannel();
        try {
            channel.write(byteBuffer);
            if (!file.renameTo(this.mFile)) {
                throw new IOException("Cannot rename the temporary file to backup file.");
            }
            channel.close();
        } catch (Throwable th) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
