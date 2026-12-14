package aws.smithy.kotlin.runtime.hashing;

/* JADX INFO: compiled from: HashFunction.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HashFunction {
    static /* synthetic */ void update$default(HashFunction hashFunction, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length - i2;
        }
        hashFunction.update(bArr, i2, i3);
    }

    byte[] digest();

    int getBlockSizeBytes();

    void reset();

    void update(byte[] bArr, int i2, int i3);
}
