package com.nexonclient.render;

import net.minecraft.client.util.BufferAllocator;

public final class OverlayAllocator {
   public static final BufferAllocator ALLOCATOR = new BufferAllocator(16384);

   private OverlayAllocator() {
   }
}
