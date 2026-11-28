package com.zenya.module.modules.smps;

/** Data-derived acceptance boundaries for isolated replacement evidence. */
public final class LegacyChunkFinderCheck {
    public static void main(String[] args) {
        require(ChunkFinderPrime.acceptReplacementEvidence(true,true,1,6,18,false),
                "crafted block enclosed in seed stone must flag");
        require(!ChunkFinderPrime.acceptReplacementEvidence(true,false,1,6,24,false),
                "perfectly enclosed natural singleton must not false flag");
        require(ChunkFinderPrime.acceptReplacementEvidence(true,false,1,6,18,true),
                "witnessed isolated natural-rock placement must flag");
        require(!ChunkFinderPrime.acceptReplacementEvidence(true,false,2,6,24,true),
                "connected replacements are not isolated");
        require(!ChunkFinderPrime.acceptReplacementEvidence(true,true,1,5,24,false),
                "open cave-face placement is not isolated");
        System.out.println("Legacy Chunk Finder evidence checks passed");
    }
    private static void require(boolean condition,String message){
        if(!condition)throw new AssertionError(message);
    }
}
