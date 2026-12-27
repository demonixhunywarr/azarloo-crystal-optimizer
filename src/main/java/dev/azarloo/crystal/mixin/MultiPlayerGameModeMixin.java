package dev.azarloo.crystal.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {

    // Runs after the normal attack packet has been sent to the server.
    @Inject(method = "attack", at = @At("TAIL"))
    private void azarloo$removeCrystal(Player player, Entity target, CallbackInfo ci) {
        if (!(target instanceof EndCrystal) || target.isRemoved()) return;
        if (player.isSpectator() || !azarloo$canDamage(player)) return;
        target.discard();
    }

    // A hit that does no damage (for example fist + Weakness) leaves the
    // crystal alive on the server, so it must stay on screen too.
    private static boolean azarloo$canDamage(Player player) {
        double[] damage = {1.0};
        player.getMainHandItem().forEachModifier(EquipmentSlot.MAINHAND, (attribute, modifier) -> {
            if (attribute.equals(Attributes.ATTACK_DAMAGE)
                    && modifier.operation() == AttributeModifier.Operation.ADD_VALUE) {
                damage[0] += modifier.amount();
            }
        });

        MobEffectInstance strength = player.getEffect(MobEffects.STRENGTH);
        if (strength != null) damage[0] += 3.0 * (strength.getAmplifier() + 1);

        MobEffectInstance weakness = player.getEffect(MobEffects.WEAKNESS);
        if (weakness != null) damage[0] -= 4.0 * (weakness.getAmplifier() + 1);

        return damage[0] > 0.0;
    }
}
