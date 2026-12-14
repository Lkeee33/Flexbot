package com.amazon.ion.impl.bin.utf8;

/* JADX INFO: loaded from: classes24.dex */
public class ByteBufferPool extends Pool<PoolableByteBuffer> {
    private static final ByteBufferPool INSTANCE = new ByteBufferPool();

    private ByteBufferPool() {
        super(new Pool.Allocator<PoolableByteBuffer>() { // from class: com.amazon.ion.impl.bin.utf8.ByteBufferPool.1
            @Override // com.amazon.ion.impl.bin.utf8.Pool.Allocator
            public /* bridge */ /* synthetic */ Poolable newInstance(Pool pool) {
                return newInstance((Pool<PoolableByteBuffer>) pool);
            }

            @Override // com.amazon.ion.impl.bin.utf8.Pool.Allocator
            public PoolableByteBuffer newInstance(Pool<PoolableByteBuffer> pool) {
                return new PoolableByteBuffer(pool);
            }
        });
    }

    public static ByteBufferPool getInstance() {
        return INSTANCE;
    }
}
