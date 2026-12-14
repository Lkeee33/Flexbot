package com.amazon.ion.impl.bin;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes24.dex */
final class PooledBlockAllocatorProvider extends BlockAllocatorProvider {
    private static final PooledBlockAllocatorProvider INSTANCE = new PooledBlockAllocatorProvider();
    private final ConcurrentMap<Integer, BlockAllocator> allocators = new ConcurrentHashMap();

    public static final class PooledBlockAllocator extends BlockAllocator {
        static final int FREE_CAPACITY = 67108864;
        private final int blockLimit;
        private final int blockSize;
        private final AtomicInteger size = new AtomicInteger(0);
        private final ConcurrentLinkedQueue<Block> freeBlocks = new ConcurrentLinkedQueue<>();

        public PooledBlockAllocator(int i2) {
            this.blockSize = i2;
            this.blockLimit = 67108864 / i2;
        }

        @Override // com.amazon.ion.impl.bin.BlockAllocator
        public Block allocateBlock() {
            Block blockPoll = this.freeBlocks.poll();
            if (blockPoll == null) {
                return new Block(new byte[this.blockSize]) { // from class: com.amazon.ion.impl.bin.PooledBlockAllocatorProvider.PooledBlockAllocator.1
                    @Override // com.amazon.ion.impl.bin.Block, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                        if (PooledBlockAllocator.this.size.getAndIncrement() >= PooledBlockAllocator.this.blockLimit) {
                            PooledBlockAllocator.this.size.decrementAndGet();
                        } else {
                            reset();
                            PooledBlockAllocator.this.freeBlocks.add(this);
                        }
                    }
                };
            }
            this.size.decrementAndGet();
            return blockPoll;
        }

        @Override // com.amazon.ion.impl.bin.BlockAllocator, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // com.amazon.ion.impl.bin.BlockAllocator
        public int getBlockSize() {
            return this.blockSize;
        }
    }

    private PooledBlockAllocatorProvider() {
    }

    public static PooledBlockAllocatorProvider getInstance() {
        return INSTANCE;
    }

    @Override // com.amazon.ion.impl.bin.BlockAllocatorProvider
    public BlockAllocator vendAllocator(int i2) {
        BlockAllocator blockAllocatorPutIfAbsent;
        if (i2 <= 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid block size: "));
        }
        BlockAllocator pooledBlockAllocator = this.allocators.get(Integer.valueOf(i2));
        return (pooledBlockAllocator != null || (blockAllocatorPutIfAbsent = this.allocators.putIfAbsent(Integer.valueOf(i2), (pooledBlockAllocator = new PooledBlockAllocator(i2)))) == null) ? pooledBlockAllocator : blockAllocatorPutIfAbsent;
    }
}
