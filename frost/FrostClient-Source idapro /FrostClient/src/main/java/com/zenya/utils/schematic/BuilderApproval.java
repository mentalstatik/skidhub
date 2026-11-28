package com.zenya.utils.schematic;

/** Single-use, local chat confirmation. Unrelated messages never authorize spending. */
public final class BuilderApproval {
    public enum Reply { NONE, YES, NO }
    private boolean pending;
    public void offer(){pending=true;}
    public void clear(){pending=false;}
    public Reply reply(String message){
        if(!pending||message==null)return Reply.NONE;
        Reply answer=switch(message.strip().toLowerCase(java.util.Locale.ROOT)){
            case "yes"->Reply.YES;
            case "no"->Reply.NO;
            default->Reply.NONE;
        };
        if(answer!=Reply.NONE)pending=false;
        return answer;
    }
    /** Number of new slots required after using matching partial stacks. */
    public static int slotsRequired(int amount,int partialRoom,int stackSize){
        if(amount<0||partialRoom<0||stackSize<1)throw new IllegalArgumentException("Invalid inventory count");
        long unstacked=Math.max(0L,(long)amount-partialRoom);
        return Math.toIntExact((unstacked+stackSize-1)/stackSize);
    }
}
