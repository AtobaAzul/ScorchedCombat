package net.atobaazul.sccombat.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.bettercombat.logic.PlayerAttackHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import top.ribs.scguns.common.GripType;
import top.ribs.scguns.item.GunItem;

@Mixin(PlayerAttackHelper.class)
public class PlayerAttackHelperMixin {
    @WrapMethod(method="isTwoHandedWielding", remap = false)
    private static boolean sccombat$isTwoHandedWielding(Player player, Operation<Boolean> original) {
        ItemStack stack = player.getMainHandItem();

        if (stack.getItem() instanceof GunItem gunItem) {
            GripType grip = gunItem.getModifiedGun(stack).determineGripType(stack);
            return !(grip == GripType.ONE_HANDED_2 || grip == GripType.ONE_HANDED);
        } else {
            return original.call(player);
        }
    }
}
