package fr.madu59.fastershadowmapper.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.item.ItemStack;

import fr.madu59.fastershadowmapper.client.compat.ModCompat;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Inject(method = "hasFoil", at = @At("HEAD"), cancellable = true)
    private void fastershadowmapper$cancelGlintRendering(CallbackInfoReturnable<Boolean> cir){
        if(ModCompat.isShadowPass()) cir.setReturnValue(false);
    }
}
