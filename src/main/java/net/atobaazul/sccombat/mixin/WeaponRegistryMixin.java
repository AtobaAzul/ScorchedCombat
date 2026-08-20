package net.atobaazul.sccombat.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.bettercombat.api.WeaponAttributes;
import net.bettercombat.api.WeaponAttributesHelper;
import net.bettercombat.logic.WeaponRegistry;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import top.ribs.scguns.common.GripType;
import top.ribs.scguns.item.GunItem;


@Mixin(WeaponRegistry.class)
public class WeaponRegistryMixin {
    @WrapMethod(method = "getAttributes(Lnet/minecraft/world/item/ItemStack;)Lnet/bettercombat/api/WeaponAttributes;", remap = false)
    private static WeaponAttributes sccombat$getAttributes(ItemStack stack, Operation<WeaponAttributes> original) {
        if (stack.getItem() instanceof GunItem gItem) {
            GripType grip = gItem.getModifiedGun(stack).determineGripType(stack);
            boolean twoHanded = !(grip == GripType.ONE_HANDED_2 || grip == GripType.ONE_HANDED);

            WeaponAttributes originalAttributes = original.call(stack);
            if (originalAttributes != null) {
                WeaponAttributes newAttributes = new WeaponAttributes(originalAttributes.attackRange(), originalAttributes.pose(), originalAttributes.offHandPose(), twoHanded, originalAttributes.category(), originalAttributes.attacks());
                return WeaponAttributesHelper.override(originalAttributes, newAttributes);
            } else {
                WeaponAttributes newAttributes = new WeaponAttributes(0, null, null, twoHanded, null, null);
                return newAttributes;
            }
        } else {
            return original.call(stack);
        }
    }
}
