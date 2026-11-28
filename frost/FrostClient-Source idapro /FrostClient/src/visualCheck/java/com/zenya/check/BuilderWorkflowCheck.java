package com.zenya.check;

import com.zenya.utils.schematic.BuilderApproval;
import static com.zenya.utils.schematic.BuilderApproval.Reply.*;

/** Spending approval is single-use, exact and cleared on cancellation. */
public final class BuilderWorkflowCheck {
    public static void main(String[] args){
        var approval=new BuilderApproval();
        require(approval.reply("yes")==NONE,"No quote must mean no authorization");
        approval.offer();
        require(approval.reply("yesterday")==NONE,"Partial word must not authorize purchases");
        require(approval.reply("yes please")==NONE,"Unrelated chat must pass through");
        require(approval.reply("  YeS  ")==YES,"Exact normalized yes confirms");
        require(approval.reply("yes")==NONE,"A quote can authorize only once");
        approval.offer();require(approval.reply("NO")==NO,"No declines");
        require(approval.reply("yes")==NONE,"Declined quotes cannot be resumed by yes");
        approval.offer();approval.clear();require(approval.reply("yes")==NONE,"Stop, reload or disconnect invalidate confirmation");
        approval.offer();require(approval.reply(null)==NONE,"Null input cannot authorize");
        require(approval.reply("yes")==YES,"Ignored chat does not consume a valid prompt");
        require(BuilderApproval.slotsRequired(64,0,64)==1,"Whole stack fits one slot");
        require(BuilderApproval.slotsRequired(65,0,64)==2,"Overflow requires another slot");
        require(BuilderApproval.slotsRequired(64,1,64)==1,"Matching partial room is used");
        require(BuilderApproval.slotsRequired(64,64,64)==0,"Existing partial slots can cover a purchase");
        require(BuilderApproval.slotsRequired(17,0,16)==2,"Nonstandard stack sizes are respected");
        require(BuilderApproval.slotsRequired(32768,0,64)==512,"Large bases must not pretend to fit in player inventory");
        require(BuilderApproval.slotsRequired(Integer.MAX_VALUE,0,64)==33554432,"Capacity math cannot overflow");
        try{BuilderApproval.slotsRequired(-1,0,64);throw new AssertionError("Negative count accepted");}catch(IllegalArgumentException expected){}
        System.out.println("Builder workflow: local approval, single-use/cancel behavior and buy-all inventory capacity passed.");
    }
    private static void require(boolean condition,String message){if(!condition)throw new AssertionError(message);}
}
