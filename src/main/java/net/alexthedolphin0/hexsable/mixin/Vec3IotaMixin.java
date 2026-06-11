package net.alexthedolphin0.hexsable.mixin;

import at.petrak.hexcasting.api.casting.iota.Vec3Iota;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.util.SableDistUtil;
import net.alexthedolphin0.hexsable.iota.SubLevelIota;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Vec3Iota.class)
public class Vec3IotaMixin {
    @WrapMethod(method = "display(DDD)Lnet/minecraft/network/chat/Component;")
    private static Component display(double x, double y, double z, Operation<Component> original) {
        Level level = SableDistUtil.getClientLevel();
        ClientSubLevel subLevel = (ClientSubLevel) Sable.HELPER.getContaining(level, new Vector3d(x,y,z));
        if (subLevel==null) return original.call(x,y,z);
        Vec3 relativePos = new Vec3(x,y,z).subtract(subLevel.getPlot().getCenterBlock().getCenter()).add(0.5, 0.5, 0.5); //Oooh magic numbers
        MutableComponent localVector = original.call(relativePos.x(), relativePos.y(), relativePos.z()).copy();
        TextColor color = localVector.getStyle().getColor();
        if (color == null) color = TextColor.fromLegacyFormat(ChatFormatting.RED);
        assert color != null;
        return localVector.append(Component.literal(": ").withColor(color.getValue())).append(SubLevelIota.Companion.display(subLevel));
    }
}
