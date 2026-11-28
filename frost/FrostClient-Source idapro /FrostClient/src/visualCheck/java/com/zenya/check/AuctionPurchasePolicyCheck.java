package com.zenya.check;

import com.zenya.utils.schematic.*;
import com.google.gson.JsonParser;
import java.math.BigDecimal;

public final class AuctionPurchasePolicyCheck {
    public static void main(String[] args){
        require(!AuctionPurchasePolicy.needsApproval(AuctionPrice.parse("$999999")),"Exact prices below one million auto-buy");
        require(AuctionPurchasePolicy.needsApproval(AuctionPrice.parse("$1000000")),"Exactly one million must ask");
        require(AuctionPurchasePolicy.needsApproval(AuctionPrice.parse("$1000001")),"Above one million must ask");
        require(AuctionPurchasePolicy.needsApproval(AuctionPrice.parse("$999K")),"Rounded price that can reach the limit must ask");
        require(!AuctionPurchasePolicy.needsApproval(AuctionPrice.parse("$998K")),"Rounded upper bound below the limit can auto-buy");
        var policy=new AuctionPurchasePolicy();
        String old=policy.offer("stone/64/$1000000/listing-a");
        require(!policy.reply("wrong-token",true),"Foreign/stale chat buttons cannot authorize");
        require(policy.reply(old,true),"Current listing can be approved");
        require(!policy.reply(old,true),"A repeated click cannot authorize twice");
        require(!policy.consume("stone/64/$2000000/listing-b"),"Approval cannot move to another listing or price");
        String token=policy.offer("listing-b");policy.reply(token,true);
        require(policy.consume("listing-b"),"Confirmed binding may be consumed");
        require(!policy.consume("listing-b"),"Purchase authorization is single-use");
        token=policy.offer("listing-c");policy.reply(token,false);
        require(!policy.consume("listing-c"),"No must never buy");
        token=policy.offer("listing-d");policy.clear();
        require(!policy.reply(token,true),"Stop/reload invalidates outstanding buttons");
        require(AuctionPurchasePolicy.canRefresh(false,false,false),"Disappearance before Yes may rescan");
        require(AuctionPurchasePolicy.canRefresh(true,true,false),"Explicit rejection after Yes may rescan");
        require(!AuctionPurchasePolicy.canRefresh(true,false,false),"Uncertain submitted purchase must not repeat");
        require(!AuctionPurchasePolicy.canRefresh(true,true,true),"Received items cannot cause a duplicate purchase");
        require(AuctionPurchasePolicy.isSoldResponse("This item has already been sold."),"Exact server rejection recognized");
        require(!AuctionPurchasePolicy.isSoldResponse("Player: This item has already been sold."),"Ordinary player chat must not trigger a retry");
        require(!AuctionPurchasePolicy.isSoldResponse("Purchase processing..."),"Unknown response is not a rejection");
        String id="b1476005-837f-4380-a64e-f9445b7715c5";
        var json=JsonParser.parseString("""
            {"title":"Are you sure you want to buy this?","type":"minecraft:multi_action",
             "body":{"type":"minecraft:item","item":{"id":"minecraft:stone","count":64},"description":{"contents":"$1000000"}},
             "actions":[
               {"label":"Yes","action":{"type":"minecraft:dynamic/custom","id":"donutdialogues:action","additions":{"cmd":"auctionbuyconfirm","args":"%s yes"}}},
               {"label":"No","action":{"type":"minecraft:dynamic/custom","id":"donutdialogues:action","additions":{"cmd":"auctionbuyconfirm","args":"%s no"}}}]}
            """.formatted(id,id)).getAsJsonObject();
        var quote=AuctionPrice.parse("$1000000");
        require(AuctionConfirmation.validate(json,"minecraft:stone",64,quote,null).equals(quote),"Auto mode validates identity even without a manual cap");
        reject(()->AuctionConfirmation.validate(json,"minecraft:stone",64,quote,new BigDecimal("999999")),"Manual budget still applies");
        reject(()->AuctionConfirmation.validate(json,"minecraft:diamond",64,quote,null),"Wrong item rejected even without a manual cap");
        reject(()->AuctionConfirmation.validate(json,"minecraft:stone",1,quote,null),"Changed quantity rejected");
        reject(()->AuctionConfirmation.validate(json,"minecraft:stone",64,AuctionPrice.parse("$500000"),null),"Changed price rejected");
        System.out.println("Auction purchasing: $1M boundary, listing-bound approval, sold refresh/uncertain outcome rules and uncapped dialog validation passed.");
    }
    private static void reject(Runnable action,String message){try{action.run();throw new AssertionError(message);}catch(IllegalArgumentException expected){}}
    private static void require(boolean value,String message){if(!value)throw new AssertionError(message);}
}
