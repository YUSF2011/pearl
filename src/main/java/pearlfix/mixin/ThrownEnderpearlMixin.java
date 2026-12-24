package pearlfix.mixin;

import java.util.Set;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ThrownEnderpearl.class)
public class ThrownEnderpearlMixin {
	// 26.3 passes only Relative.ROTATION, which zeroes velocity.
	// Adding Relative.DELTA restores the 26.2 behaviour.
	@ModifyArg(
		method = "onHit",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/portal/TeleportTransition;<init>(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;FFLjava/util/Set;Lnet/minecraft/world/level/portal/TeleportTransition$PostTeleportTransition;)V"),
		index = 5
	)
	private Set<Relative> pearlfix$keepMomentum(Set<Relative> original) {
		return Relative.union(original, Relative.DELTA);
	}
}
