package com.zenya.utils.schematic;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

/** Per-listing authorization, separate from the estimate and from other purchases. */
public final class AuctionPurchasePolicy {
    public static final BigDecimal CONFIRM_AT=new BigDecimal("1000000");
    public enum Decision { NONE, WAITING, YES, NO }
    private String token="",binding="";
    private Decision decision=Decision.NONE;
    public static boolean needsApproval(AuctionPrice price){return price.upperBound().compareTo(CONFIRM_AT)>=0;}
    public String offer(String listingBinding){token=UUID.randomUUID().toString();binding=listingBinding;decision=Decision.WAITING;return token;}
    public String token(){return token;}
    public Decision decision(){return decision;}
    public boolean reply(String replyToken,boolean yes){
        if(decision!=Decision.WAITING||!token.equals(replyToken))return false;
        decision=yes?Decision.YES:Decision.NO;return true;
    }
    public boolean consume(String listingBinding){
        boolean allowed=decision==Decision.YES&&binding.equals(listingBinding);clear();return allowed;
    }
    public void clear(){token="";binding="";decision=Decision.NONE;}
    /** Player chat must never look like a server verdict, so prefixed lines are dropped. */
    private static final java.util.regex.Pattern CHAT_PREFIX =
            java.util.regex.Pattern.compile("^([<][A-Za-z0-9_]{2,16}>\\s*|[A-Za-z0-9_]{2,16}\\s*:\\s).*");

    private static String serverText(String message){
        String text=message.replaceAll("§[0-9A-FK-ORa-fk-or]","").strip();
        return CHAT_PREFIX.matcher(text).matches()?null:text;
    }

    public static boolean isSoldResponse(String message){
        String text=serverText(message);
        if(text==null)return false;
        if(Set.of("This item has already been sold.","This item was already sold.",
                "This auction has expired.","This auction no longer exists.",
                "This item is no longer available.").contains(text))return true;
        // Live DonutSMP wording for a listing someone else took first: no money
        // moved, so the reservation is refunded and the next offer is tried.
        String lower=text.toLowerCase(java.util.Locale.ROOT);
        return lower.startsWith("this item was already bought")
                || lower.startsWith("this item has already been bought")
                || lower.startsWith("that item has already been bought")
                || lower.startsWith("this listing has already been bought")
                || lower.contains("already been bought by someone else");
    }

    /** The server confirming money actually moved, so the stock is paid for. */
    public static boolean isPurchaseConfirmation(String message){
        String text=serverText(message);
        if(text==null)return false;
        String lower=text.toLowerCase(java.util.Locale.ROOT);
        return lower.startsWith("you bought ")||lower.startsWith("you purchased ")
                || lower.startsWith("you have bought ")||lower.startsWith("you have purchased ")
                || lower.startsWith("successfully bought")||lower.startsWith("successfully purchased")
                || lower.startsWith("purchase successful");
    }
    public static boolean canRefresh(boolean purchaseSent,boolean explicitRejection,boolean delivered){
        return !delivered&&(!purchaseSent||explicitRejection);
    }
}
