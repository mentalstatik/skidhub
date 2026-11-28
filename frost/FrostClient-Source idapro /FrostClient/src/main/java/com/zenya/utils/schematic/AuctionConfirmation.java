package com.zenya.utils.schematic;

import com.zenya.utils.schematic.AuctionPrice;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigDecimal;
import java.util.UUID;

public final class AuctionConfirmation {
    private AuctionConfirmation() {
    }

    public static AuctionPrice validate(JsonObject json, String itemId, int count, AuctionPrice quote, BigDecimal available) {
        AuctionPrice price;
        if (!AuctionConfirmation.text(json.get("title")).equals("Are you sure you want to buy this?") || !json.get("type").getAsString().equals("minecraft:multi_action")) {
            throw new IllegalArgumentException("Unrecognized purchase confirmation.");
        }
        JsonObject body = json.getAsJsonObject("body");
        JsonObject item = body.getAsJsonObject("item");
        if (!body.get("type").getAsString().equals("minecraft:item") || !item.get("id").getAsString().equals(itemId) || item.get("count").getAsInt() != count) {
            throw new IllegalArgumentException("Confirmation item or quantity changed.");
        }
        JsonObject components = item.getAsJsonObject("components");
        if (components != null) {
            for (String key : components.keySet()) {
                if (key.equals("minecraft:custom_name") || key.equals("minecraft:lore")) continue;
                throw new IllegalArgumentException("Unexpected purchase item component: " + key);
            }
        }
        if ((price = AuctionPrice.parse(AuctionConfirmation.text(body.getAsJsonObject("description").get("contents")))).displayed().compareTo(quote.displayed()) != 0 || (available != null && price.upperBound().compareTo(available) > 0)) {
            throw new IllegalArgumentException("Confirmation price changed or exceeds budget.");
        }
        String yesId = null;
        String noId = null;
        for (JsonElement element : json.getAsJsonArray("actions")) {
            JsonObject button = element.getAsJsonObject();
            String label = AuctionConfirmation.text(button.get("label"));
            JsonObject action = button.getAsJsonObject("action");
            if (!action.get("type").getAsString().equals("minecraft:dynamic/custom") || !action.get("id").getAsString().equals("donutdialogues:action")) {
                throw new IllegalArgumentException("Unexpected confirmation action.");
            }
            JsonObject additions = action.getAsJsonObject("additions");
            if (!additions.get("cmd").getAsString().equals("auctionbuyconfirm")) {
                throw new IllegalArgumentException("Unexpected confirmation command.");
            }
            String[] args = additions.get("args").getAsString().split(" ");
            if (args.length != 2) {
                throw new IllegalArgumentException("Invalid confirmation token.");
            }
            UUID.fromString(args[0]);
            if (label.equals("Yes") && args[1].equals("yes") && yesId == null) {
                yesId = args[0];
                continue;
            }
            if (label.equals("No") && args[1].equals("no") && noId == null) {
                noId = args[0];
                continue;
            }
            throw new IllegalArgumentException("Unexpected or duplicate confirmation button.");
        }
        if (yesId == null || !yesId.equals(noId)) {
            throw new IllegalArgumentException("Confirmation actions do not match.");
        }
        return price;
    }

    public static String text(JsonElement value) {
        if (value == null) {
            return "";
        }
        if (value.isJsonPrimitive()) {
            return value.getAsString();
        }
        if (value.isJsonArray()) {
            StringBuilder out = new StringBuilder();
            value.getAsJsonArray().forEach(v -> out.append(AuctionConfirmation.text(v)));
            return out.toString();
        }
        JsonObject object = value.getAsJsonObject();
        return (object.has("text") ? object.get("text").getAsString() : "") + (object.has("extra") ? AuctionConfirmation.text(object.get("extra")) : "");
    }
}

