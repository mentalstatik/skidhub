package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class NameTags extends Module {

    public final BoolSetting players = this.addSetting(new BoolSetting("Players", "Tag players with their IGN", true));

    public final BoolSetting self = this.addSetting(new BoolSetting("Self", "Also tag your own player (best in 3rd person)", false));

    public final BoolSetting items = this.addSetting(new BoolSetting("Items", "Tag dropped items on the ground", true));

    public final BoolSetting hidePlayerTags = this.addSetting(new BoolSetting("Hide Player Tags", "Remove the vanilla nametag of other players — only the module's shows", true));

    public final BoolSetting hideOwnTag = this.addSetting(new BoolSetting("Hide Own Tag", "Remove your own original nametag — only the module's Self tag shows", true));

    public final BoolSetting hideOtherTags = this.addSetting(new BoolSetting("Hide Other Tags", "Also remove vanilla nametags of mobs, armor stands & frames", false));

    public final BoolSetting armor = this.addSetting(new BoolSetting("Armor", "Show a player's equipped armor above their tag", true));

    public final BoolSetting heldItem = this.addSetting(new BoolSetting("Held Item", "Show what a player is holding above their tag", true));

    public final BoolSetting health = this.addSetting(new BoolSetting("Health", "Health bar under player tags", true));

    public final BoolSetting distance = this.addSetting(new BoolSetting("Distance", "Append the distance in blocks", true));

    public final BoolSetting itemAmount = this.addSetting(new BoolSetting("Item Amount", "Show the stack size on item tags", true));

    public final NumberSetting scale = this.addSetting(new NumberSetting("Scale", "Tag size", 1.0, 0.5, 2.0, 0.1, "x"));

    public final NumberSetting opacity = this.addSetting(new NumberSetting("Opacity", "Tag transparency", 100.0, 10.0, 100.0, 5.0, "%"));

    public final NumberSetting range = this.addSetting(new NumberSetting("Range", "Only tag within this distance", 64.0, 8.0, 256.0, 4.0, "m"));

    public NameTags() {
        super("NameTags", "HUD-styled nametags for players & items", Category.MISC);
    }
}
